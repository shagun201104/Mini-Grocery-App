package com.oceanx.minigrocery

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : Activity() {
    private lateinit var adapter: CartAdapter
    private lateinit var billTextView: TextView
    private lateinit var emptyTextView: TextView
    private lateinit var checkoutButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val cartRecyclerView = findViewById<RecyclerView>(R.id.cartRecyclerView)
        billTextView = findViewById(R.id.billTextView)
        emptyTextView = findViewById(R.id.emptyTextView)
        checkoutButton = findViewById(R.id.checkoutButton)

        adapter = CartAdapter(
            onCartChanged = { refreshCart() },
            onRemoveClicked = { refreshCart() }
        )

        cartRecyclerView.layoutManager = LinearLayoutManager(this)
        cartRecyclerView.adapter = adapter

        checkoutButton.setOnClickListener {
            if (CartStore.items().isEmpty()) {
                Toast.makeText(this, "Add items before checkout", Toast.LENGTH_SHORT).show()
            } else {
                startActivity(Intent(this, CheckoutActivity::class.java))
            }
        }
    }

    override fun onResume() {
        super.onResume()
        refreshCart()
    }

    private fun refreshCart() {
        adapter.updateItems(CartStore.items())
        val itemTotal = CartStore.total()
        val deliveryCharge = if (itemTotal > 0) 20 else 0
        val finalTotal = itemTotal + deliveryCharge
        billTextView.text = "Items: Rs. $itemTotal\nDelivery: Rs. $deliveryCharge\nTotal: Rs. $finalTotal"
        emptyTextView.visibility = if (CartStore.items().isEmpty()) View.VISIBLE else View.GONE
    }
}
