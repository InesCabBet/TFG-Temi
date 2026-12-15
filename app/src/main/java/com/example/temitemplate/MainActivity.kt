/**
 * PROJECT: TFG-TEMI
 * @author Inés Cabrera Betancor
 * @start_date: 13 DEC 2026
 * @finish_date: 13 DEC 2026
 * @brief Main program file -> menu para seleccionar el id del participante
 * y poner opcion A o B
 *  Orden A: Historia 1 → Historia 2
 *  Orden B: Historia 2 → Historia 1
 *  & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" connect 10.179.135.78:5555
 */

package com.example.temitemplate

import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class MainActivity : TemiActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputId = findViewById<EditText>(R.id.input_participant)
        fun participantId() = inputId.text.toString().trim().ifEmpty { "P00" }

        findViewById<Button>(R.id.btn_orden_a).setOnClickListener {
            startActivity(StoryActivity.intent(this, "H1", "H2", participantId(), "A", 1))
        }
        findViewById<Button>(R.id.btn_orden_b).setOnClickListener {
            startActivity(StoryActivity.intent(this, "H2", "H1", participantId(), "B", 1))
        }
        // Pruebas: una sola historia
        findViewById<Button>(R.id.btn_solo_h1).setOnClickListener {
            startActivity(StoryActivity.intent(this, "H1", null, participantId(), "PRUEBA", 1))
        }
        findViewById<Button>(R.id.btn_solo_h2).setOnClickListener {
            startActivity(StoryActivity.intent(this, "H2", null, participantId(), "PRUEBA", 1))
        }

        findViewById<Button>(R.id.stop_button).setOnClickListener {
            robot.stopMovement()
            robot.cancelAllTtsRequests()
        }
    }
}
