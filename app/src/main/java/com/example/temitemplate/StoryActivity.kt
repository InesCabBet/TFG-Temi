/**
 * PROJECT: TFG-TEMI
 * @author Inés Cabrera Betancor
 * @start_date: 04 DEC 2026
 * @finish_date: 13 DEC 2026
 * @brief MOTOR DE LAS HISTORIAS (sirve para la Historia 1 y la 2).
 *  Ejecuta siempre la misma estructura: narración → pistas → narración → tarjetas.
 *  El contenido (textos, imágenes, posiciones) viene de Historia1.kt / Historia2.kt.
 */

package com.example.temitemplate

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.SystemClock
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.annotation.DrawableRes
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.Group
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

class StoryActivity : TemiActivity() {

    companion object {
        const val TAG = "STORY"

        // ================= AJUSTES (puedes cambiarlos) =================
        /** Duración de cada fase de interacción: 90 s = 1,5 min. */
        const val INTERACTION_MS = 90_000L
        /** Tiempo mínimo para contestar a una pregunta oral. */
        const val QUESTION_MIN_MS = 15_000L
        /** Pausa entre párrafos de narración (súbela si las narraciones te quedan cortas). */
        const val PAUSE_BETWEEN_PARAGRAPHS_MS = 400L
        /** Cuánto se ve cada pop-up de pista. */
        const val CLUE_POPUP_MS = 4_000L
        /** Cuánto se queda la imagen final antes de pasar a la siguiente historia / al menú. */
        const val END_HOLD_MS = 5_000L

        // --- Fase 4: tamaño y posición de tarjetas y huecos ---
        /** Ancho de cada tarjeta/hueco como fracción del ancho de pantalla (0.23 = 23 %). */
        const val TARJETA_ANCHO = 0.23f
        /** Proporción ancho/alto de tarjetas y huecos (1.55 = rectángulo apaisado). Haz tus imágenes con esta proporción. */
        const val TARJETA_PROPORCION = 1.55f
        /** Separación entre tarjetas, como fracción del ancho de pantalla. */
        const val TARJETA_SEPARACION = 0.06f
        /** Altura de la fila de tarjetas (0 = arriba del todo, 1 = abajo del todo). */
        const val FILA_TARJETAS_Y = 0.15f
        /** Altura de la fila de huecos numerados. */
        const val FILA_HUECOS_Y = 0.75f
        // ===============================================================

        const val EXTRA_STORY = "story"             // "H1" o "H2": qué historia es esta
        const val EXTRA_NEXT = "next"               // "H1", "H2" o nada: qué historia va después
        const val EXTRA_PARTICIPANT = "participant"
        const val EXTRA_ORDER = "order"             // "A" (H1→H2) o "B" (H2→H1)
        const val EXTRA_POSITION = "position"       // 1 = primera historia, 2 = segunda

        fun intent(
            ctx: Context, story: String, next: String?,
            participant: String, order: String, position: Int
        ): Intent = Intent(ctx, StoryActivity::class.java).apply {
            putExtra(EXTRA_STORY, story)
            putExtra(EXTRA_NEXT, next)
            putExtra(EXTRA_PARTICIPANT, participant)
            putExtra(EXTRA_ORDER, order)
            putExtra(EXTRA_POSITION, position)
        }
    }

    // ---- Datos de esta ejecución ----
    private lateinit var config: StoryConfig
    private var storyKey = "H2"
    private var nextStory: String? = null
    private var participant = "P00"
    private var order = "?"
    private var position = 1

    // ---- Vistas ----
    private lateinit var backgroundView: ImageView
    private lateinit var btnStart: Button
    private lateinit var cluesGroup: Group
    private lateinit var clueViews: List<TextView>
    private lateinit var popup: View
    private lateinit var popupText: TextView
    private lateinit var puenteGroup: Group
    private lateinit var slotViews: List<View>
    private lateinit var cardViews: List<View>

    // ---- Estado ----
    private var storyJob: Job? = null
    private var storyT0 = 0L
    private val foundClues = mutableSetOf<Int>()
    private val allCluesFound = CompletableDeferred<Unit>()
    private var cluesEnabled = false
    private var popupJob: Job? = null
    private val slotOccupant = arrayOfNulls<View>(3)
    private val orderCompleted = CompletableDeferred<Unit>()
    private var dragEnabled = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        storyKey = intent.getStringExtra(EXTRA_STORY) ?: "H2"
        nextStory = intent.getStringExtra(EXTRA_NEXT)
        participant = intent.getStringExtra(EXTRA_PARTICIPANT) ?: "P00"
        order = intent.getStringExtra(EXTRA_ORDER) ?: "?"
        position = intent.getIntExtra(EXTRA_POSITION, 1)
        config = Historias.get(storyKey)

        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setContentView(R.layout.activity_story)

        // Pantalla completa
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }

        backgroundView = findViewById(R.id.background)
        backgroundView.setImageResource(config.fondoFase1)

        btnStart = findViewById(R.id.btn_comenzar)
        btnStart.setOnClickListener { startStory() }
        findViewById<View>(R.id.btn_salir).setOnClickListener {
            storyJob?.cancel()
            robot.cancelAllTtsRequests()
            robot.finishConversation()
            finish()
        }

        setupClues()
        setupCards()
    }

    override fun onRobotReady(isReady: Boolean) {
        super.onRobotReady(isReady)
        if (isReady) {
            robot.hideTopBar()
            runOnUiThread { btnStart.isEnabled = true }
        }
    }

    private fun startStory() {
        if (storyJob != null) return
        btnStart.visibility = View.GONE
        storyT0 = SystemClock.elapsedRealtime()
        val dm = resources.displayMetrics
        Log.v(TAG, "Pantalla: ${dm.widthPixels}x${dm.heightPixels} px, densidad ${dm.density}")
        storyJob = lifecycleScope.launch {
            logEvent("INICIO")
            fase1(); fase2(); fase3(); fase4()
            logEvent("FIN")
            delay(END_HOLD_MS)
            val next = nextStory
            if (next != null) {
                // Pasa a la 2ª historia (se abrirá esperando a que pulses "Comenzar")
                startActivity(intent(this@StoryActivity, next, null, participant, order, 2))
            }
            finish()
        }
    }

    /*************************************************************
     * LAS 4 FASES
     *************************************************************/

    // ---------- FASE 1 - NARRACIÓN ----------
    private suspend fun fase1() {
        logEvent("F1_NARRACION_inicio")
        showBackground(config.fondoFase1)
        narrate(config.narracionFase1)
        logEvent("F1_NARRACION_fin")
    }

    // ---------- FASE 2 - INTERACCIÓN (pistas) ----------
    private suspend fun fase2() {
        showBackground(config.fondoFase2)
        positionClues()                       // coloca cada cuadrado sobre su pista en la imagen
        cluesGroup.visibility = View.VISIBLE
        say(config.instruccionFase2)

        logEvent("F2_INTERACCION_inicio")
        val t0 = SystemClock.elapsedRealtime()
        cluesEnabled = true
        val completed = withTimeoutOrNull(INTERACTION_MS) { allCluesFound.await() } != null
        cluesEnabled = false

        if (completed) {
            delay(CLUE_POPUP_MS + 500) // deja ver el último pop-up
            val remaining = INTERACTION_MS - elapsedSince(t0)
            val answer = askOrNull(config.preguntaFase2, maxOf(remaining, QUESTION_MIN_MS))
            logEvent("F2_RESPUESTA_ORAL: ${answer ?: "<sin respuesta>"}")
            say(config.respuestaFase2)
        } else {
            logEvent("F2_TIMEOUT")
            say(config.timeoutFase2)
            // "Repasamos lo que hemos encontrado": se enseñan las pistas que faltaban
            for (i in clueViews.indices) {
                if (i !in foundClues) {
                    foundClues.add(i)
                    markFound(i)
                    showPopup(config.pistas[i].popup)
                    delay(CLUE_POPUP_MS + 500)
                }
            }
        }
        popupJob?.cancel()
        popup.visibility = View.GONE
        cluesGroup.visibility = View.GONE
        logEvent("F2_INTERACCION_fin (${elapsedSince(t0) / 1000.0}s)")
    }

    // ---------- FASE 3 - NARRACIÓN ----------
    private suspend fun fase3() {
        logEvent("F3_NARRACION_inicio")
        showBackground(config.fondoFase3)
        narrate(config.narracionFase3)
        logEvent("F3_NARRACION_fin")
    }

    // ---------- FASE 4 - INTERACCIÓN (tarjetas) ----------
    private suspend fun fase4() {
        showBackground(config.fondoFase4)
        puenteGroup.visibility = View.VISIBLE
        say(config.instruccionFase4)

        logEvent("F4_INTERACCION_inicio")
        val t0 = SystemClock.elapsedRealtime()
        dragEnabled = true
        val ordered = withTimeoutOrNull(INTERACTION_MS) { orderCompleted.await() } != null
        dragEnabled = false

        if (ordered) {
            delay(600)
            val remaining = INTERACTION_MS - elapsedSince(t0)
            val answer = askOrNull(config.preguntaFase4, maxOf(remaining, QUESTION_MIN_MS))
            logEvent("F4_RESPUESTA_ORAL: ${answer ?: "<sin respuesta>"}")
        } else {
            logEvent("F4_TIMEOUT")
            say(config.timeoutFase4)
            autoSolve()
        }
        logEvent("F4_INTERACCION_fin (${elapsedSince(t0) / 1000.0}s)")

        // "Vamos a comprobarlo": fondo con las tarjetas ya ordenadas
        showBackground(config.fondoFase4Ordenado)
        puenteGroup.visibility = View.GONE
        say(config.comprobarFase4)

        // Final: fondo del equipo triunfante
        showBackground(config.fondoFinal)
        say(config.finalFase4)
    }

    /*************************************************************
     * PISTAS (fase 2)
     *************************************************************/
    private fun setupClues() {
        cluesGroup = findViewById(R.id.clues_group)
        popup = findViewById(R.id.popup)
        popupText = findViewById(R.id.popup_text)
        clueViews = listOf<TextView>(
            findViewById(R.id.clue_1), findViewById(R.id.clue_2), findViewById(R.id.clue_3)
        )
        clueViews.forEachIndexed { i, v ->
            val pista = config.pistas[i]
            v.text = pista.etiqueta
            v.setBackgroundResource(pista.imagen)
            v.setOnClickListener { onClueTapped(i) }
        }
    }

    /** Coloca cada pista exactamente sobre su sitio en la imagen de fondo de la fase 2. */
    private fun positionClues() {
        val w = backgroundView.width.toFloat()
        val h = backgroundView.height.toFloat()
        val d = backgroundView.drawable ?: return
        val iw = d.intrinsicWidth.toFloat()
        val ih = d.intrinsicHeight.toFloat()

        // El fondo usa centerCrop: se escala hasta llenar la pantalla y se recorta lo que sobra
        val scale = if (iw > 0 && ih > 0) maxOf(w / iw, h / ih) else 1f
        val dispW = if (iw > 0) iw * scale else w
        val dispH = if (ih > 0) ih * scale else h
        val offX = (w - dispW) / 2f
        val offY = (h - dispH) / 2f

        clueViews.forEachIndexed { i, v ->
            val p = config.pistas[i]
            val s = p.size * dispW
            val cx = offX + p.x * dispW
            val cy = offY + p.y * dispH
            if (cx < 0 || cx > w || cy < 0 || cy > h) {
                Log.w(TAG, "La pista ${i + 1} queda FUERA de la pantalla (el fondo se recorta)")
            }
            val lp = v.layoutParams as ConstraintLayout.LayoutParams
            lp.width = s.toInt()
            lp.height = s.toInt()
            lp.horizontalBias = ((cx - s / 2) / (w - s)).coerceIn(0f, 1f)
            lp.verticalBias = ((cy - s / 2) / (h - s)).coerceIn(0f, 1f)
            v.layoutParams = lp
            v.rotation = p.angulo
        }
    }

    private fun onClueTapped(index: Int) {
        if (!cluesEnabled) return
        val isNew = foundClues.add(index)
        markFound(index)
        showPopup(config.pistas[index].popup)
        logEvent("F2_PISTA_${index + 1}_${if (isNew) "nueva" else "repetida"}")
        if (foundClues.size == clueViews.size) allCluesFound.complete(Unit)
    }

    private fun markFound(index: Int) {
        clueViews[index].animate().alpha(0.6f).setDuration(200).start()
    }

    private fun showPopup(text: String) {
        popupJob?.cancel()
        popupJob = lifecycleScope.launch {
            popup.animate().cancel()
            popupText.text = text
            popup.alpha = 0f
            popup.visibility = View.VISIBLE
            popup.animate().alpha(1f).setDuration(250).start()
            delay(CLUE_POPUP_MS)
            popup.animate().alpha(0f).setDuration(250).start()
            delay(250)
            popup.visibility = View.GONE
        }
    }

    /*************************************************************
     * TARJETAS (fase 4): arrastrar y soltar
     *************************************************************/
    private fun setupCards() {
        puenteGroup = findViewById(R.id.puente_group)
        slotViews = listOf(
            findViewById(R.id.slot_1), findViewById(R.id.slot_2), findViewById(R.id.slot_3)
        )
        cardViews = listOf(
            findViewById(R.id.card_1), findViewById(R.id.card_2), findViewById(R.id.card_3)
        )

        // Tamaño (relativo a la pantalla) de tarjetas y huecos
        val anchoPantalla = resources.displayMetrics.widthPixels
        val w = (anchoPantalla * TARJETA_ANCHO).toInt()
        val h = (w / TARJETA_PROPORCION).toInt()
        val margen = (anchoPantalla * TARJETA_SEPARACION / 2).toInt()
        (cardViews + slotViews).forEach { v ->
            val lp = v.layoutParams as LinearLayout.LayoutParams
            lp.width = w
            lp.height = h
            lp.setMargins(margen, margen, margen, margen)
            v.layoutParams = lp
        }
        // Posición vertical: tarjetas arriba, huecos abajo
        val cardsRow = findViewById<View>(R.id.cards_row)
        val slotsRow = findViewById<View>(R.id.slots_row)
        cardsRow.layoutParams = (cardsRow.layoutParams as ConstraintLayout.LayoutParams)
            .also { it.verticalBias = FILA_TARJETAS_Y }
        slotsRow.layoutParams = (slotsRow.layoutParams as ConstraintLayout.LayoutParams)
            .also { it.verticalBias = FILA_HUECOS_Y }

        // La config tiene las tarjetas en orden correcto (0,1,2). Se muestran desordenadas: 1, 2, 0.
        val displayOrder = listOf(1, 2, 0)
        cardViews.forEachIndexed { pos, v ->
            val correctIndex = displayOrder[pos]
            val t = config.tarjetas[correctIndex]
            (v as TextView).text = t.etiqueta
            v.setBackgroundResource(t.imagen)
            v.tag = correctIndex          // el tag guarda en qué hueco debe ir
            setupDrag(v)
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun setupDrag(card: View) {
        var downRawX = 0f
        var downRawY = 0f
        var startTx = 0f
        var startTy = 0f

        card.setOnTouchListener { v, e ->
            if (!dragEnabled) return@setOnTouchListener false
            when (e.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    downRawX = e.rawX; downRawY = e.rawY
                    startTx = v.translationX; startTy = v.translationY
                    v.translationZ = 20f
                    val idx = slotOccupant.indexOf(v)
                    if (idx >= 0) slotOccupant[idx] = null
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    v.translationX = startTx + (e.rawX - downRawX)
                    v.translationY = startTy + (e.rawY - downRawY)
                    true
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    v.translationZ = 0f
                    dropCard(v)
                    true
                }
                else -> false
            }
        }
    }

    private fun dropCard(card: View) {
        val target = slotUnder(card)
        if (target >= 0 && slotOccupant[target] == null) {
            slotOccupant[target] = card
            moveCardToSlot(card, slotViews[target])
            logEvent("F4_tarjeta_${config.tarjetas[card.tag as Int].etiqueta}_en_hueco_${target + 1}")
            checkOrder()
        } else {
            returnCard(card)
        }
    }

    private fun slotUnder(card: View): Int {
        val c = IntArray(2)
        card.getLocationOnScreen(c)
        val cx = c[0] + card.width / 2f
        val cy = c[1] + card.height / 2f
        slotViews.forEachIndexed { i, slot ->
            val s = IntArray(2)
            slot.getLocationOnScreen(s)
            if (cx >= s[0] && cx <= s[0] + slot.width && cy >= s[1] && cy <= s[1] + slot.height) return i
        }
        return -1
    }

    private fun moveCardToSlot(card: View, slot: View) {
        val c = IntArray(2); val s = IntArray(2)
        card.getLocationOnScreen(c)
        slot.getLocationOnScreen(s)
        val dx = (s[0] + slot.width / 2f) - (c[0] + card.width / 2f)
        val dy = (s[1] + slot.height / 2f) - (c[1] + card.height / 2f)
        card.animate()
            .translationX(card.translationX + dx)
            .translationY(card.translationY + dy)
            .setDuration(250).start()
    }

    private fun returnCard(card: View) {
        card.animate().translationX(0f).translationY(0f).setDuration(250).start()
    }

    private fun checkOrder() {
        if (slotOccupant.any { it == null }) return
        val correct = slotOccupant.indices.all { slotOccupant[it]?.tag == it }
        dragEnabled = false
        if (correct) {
            logEvent("F4_ORDEN_CORRECTO")
            orderCompleted.complete(Unit)
        } else {
            logEvent("F4_ORDEN_INCORRECTO")
            lifecycleScope.launch {
                cardViews.forEach { shake(it) }
                delay(700)
                for (i in slotOccupant.indices) slotOccupant[i] = null
                cardViews.forEach { returnCard(it) }
                delay(300)
                dragEnabled = true
            }
        }
    }

    private fun shake(v: View) {
        v.animate().translationXBy(24f).setDuration(80).withEndAction {
            v.animate().translationXBy(-48f).setDuration(80).withEndAction {
                v.animate().translationXBy(24f).setDuration(80).start()
            }.start()
        }.start()
    }

    /** Si se acaba el tiempo, Temi coloca las tarjetas en el orden correcto. */
    private suspend fun autoSolve() {
        for (i in slotOccupant.indices) slotOccupant[i] = null
        for (i in 0..2) {
            val card = cardViews.first { it.tag == i }
            slotOccupant[i] = card
            moveCardToSlot(card, slotViews[i])
            delay(500)
        }
        delay(500)
    }

    /*************************************************************
     * UTILIDADES
     *************************************************************/

    /** Registro con tiempo relativo y hora real, para sincronizar con tu vídeo/eye-tracker. */
    private fun logEvent(event: String) {
        val rel = if (storyT0 == 0L) 0L else SystemClock.elapsedRealtime() - storyT0
        Log.v(TAG, "[$participant|orden $order|historia $storyKey (nº $position)] [+${rel / 1000.0}s | ${System.currentTimeMillis()}] $event")
    }

    private fun elapsedSince(t0: Long) = SystemClock.elapsedRealtime() - t0

    /** Temi dice un texto y espera a que termine. */
    private suspend fun say(text: String) {
        val spoken = text.trim().replace(" → ", ", ").replace("→", ",") // la flecha no se lee en voz alta
        awaitSpeak(spoken, isShowOnConversationLayer = false)
    }

    private suspend fun narrate(paragraphs: List<String>) {
        for (p in paragraphs) {
            say(p)
            delay(PAUSE_BETWEEN_PARAGRAPHS_MS)
        }
    }

    /** Pregunta oral: devuelve lo que dijo el usuario o null si no contesta a tiempo. */
    private suspend fun askOrNull(question: String, timeoutMs: Long): String? {
        val answer = withTimeoutOrNull(timeoutMs) { awaitAskQuestion(question) }
        if (answer == null) robot.finishConversation()
        return answer
    }

    /** Cambia el fondo con un pequeño fundido. */
    private suspend fun showBackground(@DrawableRes res: Int) {
        backgroundView.animate().alpha(0f).setDuration(250).start()
        delay(250)
        backgroundView.setImageResource(res)
        backgroundView.animate().alpha(1f).setDuration(250).start()
        delay(250)
    }
}
