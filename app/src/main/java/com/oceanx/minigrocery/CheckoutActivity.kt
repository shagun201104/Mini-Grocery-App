package com.oceanx.minigrocery

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast

class CheckoutActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val addressEditText = findViewById<EditText>(R.id.addressEditText)
        val codRadioButton = findViewById<RadioButton>(R.id.codRadioButton)
        val summaryTextView = findViewById<TextView>(R.id.summaryTextView)
        val placeOrderButton = findViewById<Button>(R.id.placeOrderButton)

        val total = CartStore.total() + 20
        summaryTextView.text = orderSummary(total)

        placeOrderButton.setOnClickListener {
            val address = addressEditText.text.toString().trim()
            if (address.length < 8) {
                Toast.makeText(this, "Please enter full address", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val paymentMode = if (codRadioButton.isChecked) "Cash on Delivery" else "Online Payment"
            val intent = Intent(this, SuccessActivity::class.java)
            intent.putExtra("order_id", "ORD${System.currentTimeMillis().toString().takeLast(6)}")
            intent.putExtra("payment_mode", paymentMode)
            intent.putExtra("order_total", total)
            intent.putExtra("order_summary", orderSummary(total))
            startActivity(intent)
            finish()
        }
    }

    private fun orderSummary(total: Int): String {
        val products = CartStore.items().joinToString("\n") {
            "${it.product.name} x ${it.quantity} = Rs. ${it.product.price * it.quantity}"
        }
        return "$products\n\nDelivery: Rs. 20\nTotal: Rs. $total"
    }
}
