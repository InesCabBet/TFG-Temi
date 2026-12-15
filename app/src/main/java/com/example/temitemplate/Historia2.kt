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

object Historia2 {
    val config = StoryConfig (
      // FASE 1 -> NARRATION
      fondoFase1 = R.drawable.h2_f1_isla_perdida,
      narracionFase1 = listOf(
          "¡Hola! Hoy vamos a embarcarnos en una aventura muy especial. Nuestra historia comienza en una pequeña isla que acaba de aparecer en los mapas de una expedición. " +
          "Se encuentra rodeada de montañas, bosques tropicales y playas escondidas.\n" +
          "Un grupo de exploradores ha llegado hasta allí con una misión: encontrar un antiguo observatorio que, según cuentan las leyendas, fue construido hace cientos de años en lo alto de la isla. " +
          "En la expedición participan tres personas.\n" +
          "Laura, ella es la guía, conoce muy bien la naturaleza y sabe orientarse en lugares desconocidos.\n" +
          "Daniel el cartógrafo del equipo, estudia mapas y descubre rutas que permitan avanzar sin perderse.\n" +
          "Alex es el historiador, es curioso, valiente y siempre está dispuesto a investigar lugares nuevos\n" +
          "Al llegar a la isla, los tres descubren que el camino hacia el observatorio no aparece en los mapas actuales." +
          " Sin embargo, encuentran cosas extrañas cerca de la playa, pero nadie sabe qué significan.  \n" +
          "La expedición tendrá que investigar los alrededores y reunir todas las pistas posibles. ¡Ayúdalos!\n"
      ),
      // FASE 2 -> Interaction
      fondoFase2 = R.drawable.h2_f1_isla_perdida,
      instruccionFase2 = "Explora la playa, hay 3 elementos que podrían ayudarnos a encontrar el observatorio. Toca la pantalla para encontrar cada uno e investigar las pistas.",
      pistas = listOf (
          Pista(
            etiqueta = "Mapa",
            imagen = R.drawable.h2_f2_mapa,
            popup = "Es un mapa escondido. Muestra una parte del terreno y la ubicación aproximada del puente.",
            x = 0.06f, y = 0.70f// En caso de que lo dibuje fuera abrir en paint y mirar pixeles y dividir por la
            // dimension de ña imagen (960x540) oner el cursor encima de la imagen y te sale ej:29,387
          ),
          Pista(
            etiqueta = "Piedra",
            imagen = R.drawable.h2_f2_piedra,
            popup = "La inscripción contiene una referencia a la antigua ruta.",
            x = 0.85f, y = 0.66f
          ),
          Pista(
            etiqueta = "Árbol",
            imagen = R.drawable.h2_f2_flecha_arbol,
            popup = "El símbolo señala hacia el interior de la isla.",
            x = 0.97f, y = 0.55f
          ),
      ),
      preguntaFase2 = "Ahora que hemos encontrado las tres pistas, ¿cuál crees que nos puede ayudar más a encontrar el observatorio?",
      respuestaFase2 =  "¡Buena observación! Cada descubrimiento puede ayudarnos a encontrar el camino.",
      timeoutFase2 = "Vamos a repasar lo que hemos encontrado",
      // FASE 3 -> Narration
      fondoFase3 = R.drawable.h2_f3_bosque,
      narracionFase3 = listOf (
          "Nuestro equipo ha conseguido reunir las tres pistas. Ahora tenemos que averiguar cómo utilizarlas para llegar al observatorio.\n" +
          "Daniel observa el fragmento de mapa y descubre que representa una parte de la isla que no aparece en los mapas actuales. " +
          "Se ve un pequeño puente que conecta dos zonas del bosque.\n" +
          "Laura examina el símbolo del árbol. Su orientación coincide con la dirección que aparece en el fragmento de mapa. " +
          "Parece que ambas pistas señalan hacia el mismo lugar.\n" +
          "Después, Alex lee con atención la inscripción de la piedra. " +
          "Aunque esté un poco desgastado, consigue interpretar un mensaje que habla de un camino que debe seguirse en un orden concreto.\n" +
          "El equipo decide avanzar hacia el interior de la isla. Tras caminar durante un rato, encuentran el puente que aparecía en el mapa. " +
          "Está bastante deteriorado y algunas de sus partes parecen inestables." +
          "Al otro lado se distingue un sendero que sube hacia lo alto de la montaña. " +
          "Laura cree que debe ser el camino al observatorio.\n" +
          "Pero antes de cruzar, los exploradores necesitan organizarse.\n"
      ),
      fondoFase4 = R.drawable.h2_f4_bosque_azul,
      instruccionFase4 = "Tenemos que preparar nuestra expedición. Arrastra las tres tarjetas para colocar los pasos en el orden que consideres correcto",
      // Correct order -> the main will show them in random order
      tarjetas = listOf (
          Tarjeta("Cuerda", R.drawable.h2_f4_carta_cuerda),     // 1º asegurar el puente
          Tarjeta("Linterna", R.drawable.h2_f4_carta_linterna), // 2º iluminar el sendero
          Tarjeta("Brújula", R.drawable.h2_f4_carta_brujula)    // 3º orientarse
      ),
      preguntaFase4 = "¿Que crees que encontraremos al otro lado del puente?",
      respuestaFase4 = "¡Seguro que sí!",
      timeoutFase4 = "¡Parece que necesitamos un poco de ayuda para continuar! No pasa nada, vamos a organizar juntos los pasos",
      comprobarFase4 = "Primero aseguramos el puente con la cuerda, luego usamos la linterna para iluminar el sendero y finalmente consultamos la brújula para seguir la dirección correcta.",
      fondoFase4Ordenado = R.drawable.h2_f4_ordenado,
      fondoFinal = R.drawable.h2_final,
      finalFase4 =  "Lo hemos conseguido. El equipo ha conseguido llegar al observatorio. Enhorabuena, hemos descubierto los secretos de la isla."
    )
}