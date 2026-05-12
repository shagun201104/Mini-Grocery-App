package com.oceanx.minigrocery

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val mobileEditText = findViewById<EditText>(R.id.mobileEditText)
        val otpEditText = findViewById<EditText>(R.id.otpEditText)
        val loginButton = findViewById<Button>(R.id.loginButton)

        loginButton.setOnClickListener {
            val mobile = mobileEditText.text.toString().trim()
            val otp = otpEditText.text.toString().trim()

            if (mobile.length != 10) {
                Toast.makeText(this, "Enter 10 digit mobile number", Toast.LENGTH_SHORT).show()
            } else if (otp != "1234") {
                Toast.makeText(this, "OTP should be 1234", Toast.LENGTH_SHORT).show()
            } else {
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            }
        }
    }
}
