/**
 * PROJECT: TGF-TEMI
 * @author Inés Cabrera Betancor
 * @start_date 28 NOV 2026
 * @finish_date
 * @brief STORY 1 -> THE MISTERY OF BLACKWOOD'S MANSION
 * In this file we have the configuration of texts and images of all fases of the
 * experiment and where the clues/widgets are on the screen.
 * Keep in mind images are called using R.drawable.name and are located on the
 * app/src/main/res/drawable/ folder
 */
package com.example.temitemplate

object Historia1 {
    val config = StoryConfig (
        fondoFase1 = R.drawable.h1_f1,
        narracionFase1 = listOf (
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
        fondoFase2 = R.drawable.h1_f1,
        instruccionFase2 = "Explora el salón, hay 3 elementos que podrían ayudarnos a resolver el misterio. Toca la pantalla para encontrar cada uno e investigar las pistas.",
        pistas = listOf (
            Pista(
                etiqueta = "Huella",
                imagen = R.drawable.h1_f2_huellas,
                popup = "Indica que alguien entró recientemente desde el jardín trasero bajo la lluvia.\n",
                x = 0.06f, y = 0.70f
            ),
            Pista(
                etiqueta = "Carta",
                imagen = R.drawable.h1_f2_carta,
                popup = "Muestra el horario escrito a mano con la hora exacta de la desaparición del reloj.\n",
                x = 0.85f, y = 0.66f
            ),
            Pista(
                etiqueta = "Llave dorada",
                imagen = R.drawable.h1_f2_llave,
                popup = "Indica que pertenece al mecanismo de una puerta secreta oculta en la biblioteca.",
                x = 0.97f, y = 0.55f
            ),
        ),
        preguntaFase2 = "Ahora que hemos encontrado las tres pistas, ¿cuál crees que puede ayudar más a descubrir qué pasó?",
        respuestaFase2 = "¡Buena observación! Cada descubrimiento nos acerca un paso más a resolver el misterio.",
        timeoutFase2 = "¡Se nos acaba el tiempo, explorador! No te preocupes, vamos a repasar lo que hemos encontrado.",
        fondoFase3 = R.drawable.h1_f3,
        narracionFase3 = listOf(
            "Nuestro equipo de detectives ha conseguido reunir las tres pistas clave." +
            "Ahora debemos actuar con rapidez, averiguar cómo combinarlas para seguir el rastro del sospechoso.\n" +
            "Hugo saca su lupa y analiza minuciosamente la huella embarrada." +
            "Observa el tipo de barro y descubre que coincide exactamente con la tierra del jardín trasero." +
            "Deduce que alguien entró apresuradamente justo antes de que la luz se apagara.\n" +
            "A continuación, María examina los bordes de la nota rota." +
            "Al unir los fragmentos, comprueba que el horario anotado encaja a la perfección con la hora en que se escuchó un misterioso ruido detrás de las paredes del salón." +
            "Ambas pistas parecen apuntar a una misma dirección.\n" +
            "Por último, Sofía toma la llave dorada en sus manos." +
            "Al observar y mirar el grabado de su empuñadura, reconoce de inmediato el escudo de la familia Blackwood:" +
            "es la llave antigua que abre el pasadizo secreto que conecta el salón directamente con la gran biblioteca.\n" +
            "El equipo decide adentrarse en el pasadizo oscuro." +
            "Tras caminar en silencio entre muros de piedra y esquivar viejas telarañas, llegan frente a la puerta" +
            "secreta de la biblioteca. Sin embargo, el paso está bloqueado por un mecanismo antiguo de tres cierres y" +
            "la penumbra no se deja ver con claridad. Al otro lado de la madera se escucha un leve crujido." +
            "María está convencida de que el reloj todavía está dentro." +
            "Pero antes de abrir la puerta y cruzar, los detectives tienen que organizarse bien.\n"
        ),
        fondoFase4 = R.drawable.h1_f4_pasillo_amarillo,
        instruccionFase4 = "Tenemos que preparar nuestra entrada. Arrastra las tres tarjetas para colocar los pasos en el orden que consideres correcto",
        tarjetas = listOf (
            Tarjeta("Notas", R.drawable.h1_f4_notas),
            Tarjeta("Linterna UV", R.drawable.h1_f4_linterna_uv),
            Tarjeta("Llave dorada", R.drawable.h1_f4_llave),
        ),
        preguntaFase4 = "¿Quién crees que estará al otro lado de la puerta?",
        respuestaFase4 = "¡Buena respuesta! Vamos a comprobarlo.",
        timeoutFase4 = "¡Parece que necesitamos un poco de ayuda para continuar! No pasa nada, vamos a organizar juntos los pasos",
        comprobarFase4 = "Vamos a comprobarlo. Primero usamos la nota que encontramos antes con otros libros para inspeccionar detalladamente los cerrojos, luego aplicamos la linterna UV para asegurar las huellas del pomo y finalmente introducimos la llave dorada para encajar el mecanismo.",
        fondoFase4Ordenado = R.drawable.h1_f4_ordenado,
        fondoFinal = R.drawable.h1_final,
        finalFase4 = "¡Lo hemos conseguido! El equipo ha logrado abrir la puerta de la biblioteca, acorralar al sospechoso y recuperar el valioso reloj de bolsillo.",
    )
}