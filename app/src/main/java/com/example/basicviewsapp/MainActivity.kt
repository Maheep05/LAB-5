package com.example.basicviewsapp

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageButton
import android.widget.RadioGroup
import android.widget.ToggleButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Connect Kotlin with XML layout
        setContentView(R.layout.activity_main)

        // Find Views
        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        val emailEditText = findViewById<EditText>(R.id.emailEditText)
        val phoneEditText = findViewById<EditText>(R.id.phoneEditText)

        val genderRadioGroup =
            findViewById<RadioGroup>(R.id.genderRadioGroup)

        val androidCheckBox =
            findViewById<CheckBox>(R.id.androidCheckBox)

        val webCheckBox =
            findViewById<CheckBox>(R.id.webCheckBox)

        val aiCheckBox =
            findViewById<CheckBox>(R.id.aiCheckBox)

        val notificationToggleButton =
            findViewById<ToggleButton>(R.id.notificationToggleButton)

        val submitButton =
            findViewById<Button>(R.id.submitButton)

        val clearImageButton =
            findViewById<ImageButton>(R.id.clearImageButton)


        // Submit Button
        submitButton.setOnClickListener {

            // Get user input
            val name = nameEditText.text.toString()
            val email = emailEditText.text.toString()
            val phone = phoneEditText.text.toString()

            // Get selected gender
            val selectedGenderId =
                genderRadioGroup.checkedRadioButtonId

            var gender = "Not selected"

            if (selectedGenderId != -1) {

                val selectedRadioButton =
                    findViewById<android.widget.RadioButton>(
                        selectedGenderId
                    )

                gender = selectedRadioButton.text.toString()
            }

            // Get selected interests
            val interests = mutableListOf<String>()

            if (androidCheckBox.isChecked) {
                interests.add("Android Development")
            }

            if (webCheckBox.isChecked) {
                interests.add("Web Development")
            }

            if (aiCheckBox.isChecked) {
                interests.add("AI / ML")
            }

            // Get notification status
            val notificationsEnabled =
                notificationToggleButton.isChecked

            // Validate name
            if (name.isEmpty()) {

                nameEditText.error = "Please enter your name"
                return@setOnClickListener
            }

            // Display result
            val message = """
                Name: $name
                Email: $email
                Phone: $phone
                Gender: $gender
                Interests: ${interests.joinToString(", ")}
                Notifications: ${
                if (notificationsEnabled) "ON" else "OFF"
            }
            """.trimIndent()

            Toast.makeText(
                this,
                message,
                Toast.LENGTH_LONG
            ).show()
        }


        // Clear Button
        clearImageButton.setOnClickListener {

            // Clear text fields
            nameEditText.text.clear()
            emailEditText.text.clear()
            phoneEditText.text.clear()

            // Clear radio buttons
            genderRadioGroup.clearCheck()

            // Clear checkboxes
            androidCheckBox.isChecked = false
            webCheckBox.isChecked = false
            aiCheckBox.isChecked = false

            // Reset toggle
            notificationToggleButton.isChecked = true

            Toast.makeText(
                this,
                "Form cleared",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
