/**
 * PROJECT: TFG-TEMI
 * @author Inés Cabrera Betancor
 * @start_date: 04 DEC 2026
 * @finish_date: 13 DEC 2026
 * @brief Story config file where we determine the things a story
 * must have to be considered completed
 */

package com.example.temitemplate

import androidx.annotation.DrawableRes

/**
 * Una pista tocable en la fase 2.
 * x, y = CENTRO de la pista como fracción de la IMAGEN DE FONDO de la fase 2
 *        (0.0 = izquierda/arriba, 1.0 = derecha/abajo). En Paint: píxel del centro / tamaño de la imagen.
 * size   = lado del cuadrado como fracción del ancho de la imagen (también es la zona que se toca).
 * angulo = giro en grados (opcional).
 */
data class Pista(
    val etiqueta: String,            // texto provisional que se ve mientras no haya imagen ("" para no mostrar nada)
    @DrawableRes val imagen: Int,
    val popup: String,               // mensaje que aparece al tocarla
    val x: Float,
    val y: Float,
    val size: Float = 0.08f,
    val angulo: Float = 0f
)

/** Una tarjeta de la fase 4. */
data class Tarjeta(
    val etiqueta: String,            // texto provisional ("" para no mostrar nada)
    @DrawableRes val imagen: Int
)

data class StoryConfig(
    // FASE 1 - NARRACIÓN
    @DrawableRes val fondoFase1: Int,
    val narracionFase1: List<String>,

    // FASE 2 - INTERACCIÓN (3 pistas)
    @DrawableRes val fondoFase2: Int,
    val instruccionFase2: String,
    val pistas: List<Pista>,
    val preguntaFase2: String,
    val respuestaFase2: String,
    val timeoutFase2: String,

    // FASE 3 - NARRACIÓN
    @DrawableRes val fondoFase3: Int,
    val narracionFase3: List<String>,

    // FASE 4 - INTERACCIÓN (3 tarjetas)
    @DrawableRes val fondoFase4: Int,
    val instruccionFase4: String,
    val tarjetas: List<Tarjeta>,     // IMPORTANTE: en el ORDEN CORRECTO (la app las desordena sola)
    val preguntaFase4: String,
    val timeoutFase4: String,
    val respuestaFase4: String,
    val comprobarFase4: String,
    @DrawableRes val fondoFase4Ordenado: Int,
    @DrawableRes val fondoFinal: Int,
    val finalFase4: String
)

/** Aquí se registran las historias. "H1" = Historia 1, "H2" = Historia 2. */
object Historias {
    fun get(clave: String): StoryConfig = when (clave) {
        "H1" -> Historia1.config
        else -> Historia2.config
    }
}
