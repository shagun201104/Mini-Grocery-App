package com.oceanx.minigrocery

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class SuccessActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        val orderDetailsTextView = findViewById<TextView>(R.id.orderDetailsTextView)
        val homeButton = findViewById<Button>(R.id.homeButton)

        val orderId = intent.getStringExtra("order_id") ?: "ORD100001"
        val paymentMode = intent.getStringExtra("payment_mode") ?: "Cash on Delivery"
        val total = intent.getIntExtra("order_total", 0)
        val summary = intent.getStringExtra("order_summary") ?: ""

        orderDetailsTextView.text =
            "Order ID: $orderId\nDelivery Time: 25 minutes\nPayment: $paymentMode\n\n$summary"

        CartStore.clear()

        homeButton.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}
