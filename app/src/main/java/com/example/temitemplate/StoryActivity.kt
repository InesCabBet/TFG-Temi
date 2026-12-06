/**
 * PROJECT: TFG-TEMI
 * @author Inés Cabrera Betancor
 * @start_date 05 DEC 2026
 * @finish_date
 * @brief File that describes the behaviour of the stories
 * and their sequence on Temi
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
        const val INTERACTION_MS = 90_000L               // Duración de interacciones ->1,5min
        const val QUESTION_MIN_MS = 15_000L             // Duracion para responder a la pregunta
        const val PAUSE_BETWEEN_PARAGRAPHS_MS = 400L
        const val CLUE_POPUP_MS = 4_000L                // Cuánto se ve cada popup de pista
        const val END_HOLD_MS = 5_000L                  // Cuánto se queda la image final hasta pasar a la siguiente historia

        // FASE 4 -> configuracion de tarjetas (tamañano y posición) y los huecos
        const val TARJETA_ANCHO = 0.23f         // Ancho de cada tarjeta como fracción del acho de pantalla (23%=0.23)
        const val TARJETA_PROPORCION = 1.55f    // Proporcion alto-ancho de tarjetas y huecos
        const val TARJETA_SEPARACION = 0.06f
        const val FILA_TARJETAS_Y = 0.15f   // Altura de fila de tarjetas
        const val FILA_HUECOS_Y = 0.75f     // Altura de fila de huecos

        const val EXTRA_STORY = "story"     // H1 o H2 cual es la actual
        const val EXTRA_NEXT = "next"       // cual es la siguiente H1 o H2
        const val EXTRA_PARTICIPANT = "participant"
        const val EXTRA_ORDER = "order"       // A (1->2) -- B (2->1)
        const val EXTRA_POSITION = "postion"  // 1 = primera historia, 2 = segunda historia

        fun intent (
            ctx: Context, story: String, next: String?,
            participant:String, order: String, position: Int
        ): Intent = Intent(ctx, StoryActivity::class.java).apply {
            putExtra(EXTRA_STORY, story)
            putExtra(EXTRA_NEXT, next)
            putExtra(EXTRA_PARTICIPANT, participant)
            putExtra(EXTRA_ORDER,order)
            putExtra(EXTRA_POSITION, position)
        }
    }
    // Data for this execution
    private lateinit var config: StoryConfig
    private var storyKey = "H2"
    private var nextStory: String? = null
    private var participant = "P00"
    private var order = '?'
    private var position = 1
    // vistas
    private lateinit var backgroundview: ImageView
    private lateinit var  btnStart: Button
    private lateinit var cluesGroup: Group
    private lateinit var clueViews: List<TextView>
    private lateinit var popup: View
    private lateinit var popupText: TextView
    private lateinit var puenteGroup: Group
    private lateinit var slotViews: List<View>
    private lateinit var cardViews: List<View>

    // Estado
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
        storyKey = intent.getStringExtra(EXTRA_STORY) ? : "H2"
        nextStory = intent.getStringExtra(EXTRA_NEXT)
        participant = intent.getStringExtra(EXTRA_PARTICIPANT) ? : "P00"
        order = intent.getStringExtra(EXTRA_ORDER) ?: "?"
        position = intent.getIntExtra(EXTRA_POSITION, 1)
        config = Stories.get(storyKey)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setContentView(R.layout.activity_story)

        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
        backgroundview = findViewById(R.id.background)
        backgroundview.setImageResource(config.backgroundF1)

        btnStart = findViewById(R.id.btn_comenzar)
        btnStart.setOnClickListener { startStory () }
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
        if(isReady) {
            robot.hideTopBar()
            runOnUiThread { btnStart.isEnabled = true }
        }
    }

    private fun startStory() {
        if (storyJob != null) return
        btnStart.visibility = View.GONE
        storyT0 = SystemClock.elapsedRealtime()
        val dm = resources.displayMetrics
        Log.v(TAG, "Pantalla: ${dm.witdhPixels}x${dm.heightPixels} px, densidad ${dm.density}")
        storyJob = lifecycleScope.launch {
            logEvent("INICIO")
            fase1(); fase2(); fase3(); fase4()
            logEvent("FIN")
            delay(END_HOLD_MS)
            val next = nextStory
            if (next != null) {
                startActivity(intent(this@StoryActivity, next, null, participant, order, 2))
            }
            finish()
        }
    }

    /*************************************
     * FASE
     *************************************/
    private suspend fun fase1() {
        logEvent("F1_Na")
    }
}