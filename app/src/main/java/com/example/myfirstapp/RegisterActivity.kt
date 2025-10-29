package com.example.myfirstapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val radioGroup = findViewById<RadioGroup>(R.id.rg_jenis_kelamin)
        val checkBox = findViewById<CheckBox>(R.id.cb_setuju)
        val spinner = findViewById<Spinner>(R.id.spinner_domisili)
        val button = findViewById<Button>(R.id.btn_register)

        button.setOnClickListener {
            val selectedRadioButtonId = radioGroup.checkedRadioButtonId
            val jenisKelamin = if (selectedRadioButtonId != -1) {
                val selectedRadioButton = findViewById<RadioButton>(selectedRadioButtonId)
                when (selectedRadioButton.id) {
                    R.id.rb_pria -> "Pria"
                    R.id.rb_wanita -> "Wanita"
                    else -> ""
                }
            } else {
                ""
            }

            val isChecked = checkBox.isChecked
            val domisili = spinner.selectedItem.toString()

            Toast.makeText(this, "Jenis Kelamin : $jenisKelamin, Setuju : $isChecked, Domisili: $domisili", Toast.LENGTH_SHORT).show()
            
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
    }
}
