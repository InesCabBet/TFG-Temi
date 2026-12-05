/**
 * PROJECT: TFG-TEMI
 * @author Inés Cabrera Betancor
 * @start_date: 04 DEC 2026
 * @finish_date:
 * @brief STORY 2 -> THE LOST ISLAND ADVENTURE
 * In this file we have the configuration of texts and images of all fases of the
 * experiment and where the clues/widgets are on the screen.
 * Keep in mind images are called using R.drawable.name and are located on the
 * app/src/main/res/drawable/ folder
 */

package com.example.temitemplate

object Story2 {
    val config = StoryConfig (
      // FASE 1 -> NARRATION
      backgroundF1 = R.drawable.isla_perdida,
      narrationF1 = listOf(
          "¡Hola! Hoy vamos a embarcarnos en una aventura muy especial. Nuestra historia comienza en una pequeña isla que acaba de aparecer en los mapas de una expedición. " +
          "Se encuentra rodeada de montañas, bosques tropicales y playas escondidas.\n" +
          "Un grupo de exploradores ha llegado hasta allí con una misión: encontrar un antiguo observatorio que, según cuentan las leyendas, fue construido hace cientos de años en lo alto de la isla. " +
          "En la expedición participan tres personas.\n" +
          "Laura, ella es la guía, conoce muy bien la naturaleza y sabe orientarse en lugares desconocidos.\n" +
          "Daniel el cartógrafo del equipo, estudia mapas y descubre rutas que permitan avanzar sin perderse.\n" +
          "Alex es el historiador, es curioso, valiente y siempre está dispuesto a investigar lugares nuevos\n" +
          "Al llegar a la isla, los tres descubren que el camino hacia el observatorio no aparece en los mapas actuales. Sin embargo, encuentran cosas extrañas cerca de la playa, pero nadie sabe qué significan.  \n" +
          "La expedición tendrá que investigar los alrededores y reunir todas las pistas posibles. ¡Ayúdalos!\n"
      ),
      backgroundF2 =
    )
}