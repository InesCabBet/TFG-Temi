/**
 * PROJECT: TGF TEMI
 * @author Inés Cabrera Betancor
 * @start_date: 28 NOV 2026
 * @finish_date:
 * @brief STORY 1 -> THE MISTERY OF BLACKWOOD'S MANSION
 * In this file we have the configuration of texts and images of all fases of the
 * experiment and where the clues/widgets are on the screen.
 * Keep in mind images are called using R.drawable.name and are located on the
 * app/src/main/res/drwable/ folder
 */
package com.example.temitemplate

object Historia1 {
    val config = StoryConfig (
        backgroundF1 = R.drawable.h1_f1,
        narrationF1 = listOf (
            "¡Hola! Hoy nos espera un misterio lleno de secretos y enigmas por resolver. Nuestra historia comienza en la majestuosa mansión Blackwood, una antigua residencia llena de pasadizos, retratos antiguos y salones oscuros. " +
            "Esta noche ha ocurrido algo inesperado: durante la recepción de la velada, justo cuando el reloj de la torre daba las doce campanadas, la luz se apagó por completo. " +
            "Al volver la iluminación, el valioso reloj de bolsillo de la familia había desaparecido de su vitrina de cristal.\n" +
            "Un equipo de tres investigadores ha llegado a la mansión con la misión de descubrir qué ha ocurrido y recuperar el objeto robado antes de que el sospechoso escape. Ellos son:\n" +
            "María → la detective, una experta observadora capaz de encontrar las pistas más pequeñas que a cualquiera se le pasarían por alto.\n" +
            "Hugo → el analista, encargado de examinar las huellas, descifrar códigos y deducir cómo sucedieron los hechos paso a paso.\n" +
            "Sofía → la historiadora, que conoce al detalle todos los rincones, historias y pasajes ocultos de la mansión.\n" +
            "Al entrar en el gran salón, los tres descubren que la habitación estaba cerrada por dentro en el momento del robo y nadie vio salir a nadie." +
            "Sin embargo, hay algunos objetos fuera de lugar que llaman la atención de nuestro equipo. " +
            "Para poder resolver este misterio, se tendrá que investigar cuidadosamente el salón y reunir todas las pistas posibles. Necesitamos tu ayuda.\n"
        ),
        backgroundF2 = R.drawable.h1_f2,
        instructions
    )
}