/**
 * PROJECT -> TFG TEMI
 * @author Inés Cabrera Betancor
 * @start_date: 24 NOV 2026
 * @finish_date: 26 NOV 2026
 * @brief This file contains the class StoryConfig that defines all the
 * things a Story must have. Then in files story 1 and 2 we define the
 * actual storys that will be projected on Temi
 */

package com.example.temitemplate

import androidx.annotation.DrawableRes

/**
 * A touchable clue for the first interaction on the story.
 * x & y represent its position on the screen (0.0= left/up, 1.0= right/down)
 */
data class Clue (
    val label: String,  // provisional text while there is no image ("" to show nothing)
    @DrawableRes val image: Int,
    val popup: String,
    val x: Float,
    val y: Float
)

/**
 * Widget that on interaction 2 must be move to match the correct order for the mission
 */
data class Widget (
    val label: String,
    @DrawableRes val image: Int
)

data class StoryConfig (
    // FASE 1 - Narration
    @DrawableRes val backgroundF1: Int,
    val narrationF1: List<String>,

    // FASE 2 - Interaction 3 clues
    @DrawableRes val backgroundF2: Int,
    val instructionsF2: String,
    val clues: List<Clue>,
    val questionF2: String,
    val answerF2: String,
    val timeutF2: String,

    // FASE 3 - Narration
    @DrawableRes val backgroundF3: Int,
    val narrationF3: List <String>,

    // FASE 4 - Interaction
    @DrawableRes val backgroundF4: Int,
    val instructionsF4: String,
    val widgets: List<Widget>,  // in the correct order -> then we implement the algorithm to mix them
    val questionF4: String,
    val answerF4: String,
    val timeoutF4: String,
    val checkF4: String,
    @DrawableRes val orderedF4: Int,
    @DrawableRes val finalbackground: Int,
    val finalF4: String
)

/**
 * This is how we registered the stories, using the acronym H1 to relate to the
 * mistery story and H2 to refer to the adventure story
 */
object Stories {
    fun get(key: String): StoryConfig = when(key) {
        "H1" -> Story1.config
        else -> Story2.config
    }
}