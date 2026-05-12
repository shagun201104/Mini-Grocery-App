package com.oceanx.minigrocery

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : Activity() {
    private lateinit var adapter: ProductAdapter
    private var selectedCategory = "All"
    private var searchText = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val productRecyclerView = findViewById<RecyclerView>(R.id.productRecyclerView)
        val categoryLayout = findViewById<LinearLayout>(R.id.categoryLayout)
        val searchEditText = findViewById<EditText>(R.id.searchEditText)
        val cartButton = findViewById<Button>(R.id.cartButton)

        adapter = ProductAdapter(emptyList()) { product ->
            CartStore.addProduct(product)
            Toast.makeText(this, "${product.name} added", Toast.LENGTH_SHORT).show()
        }

        productRecyclerView.layoutManager = LinearLayoutManager(this)
        productRecyclerView.adapter = adapter

        ProductRepository.categories.forEach { category ->
            val button = Button(this)
            button.text = category
            button.textSize = 14f
            button.isAllCaps = false
            button.setBackgroundResource(R.drawable.bg_chip)
            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 10, 0)
            categoryLayout.addView(button, params)

            button.setOnClickListener {
                selectedCategory = category
                showProducts()
            }
        }

        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchText = s.toString()
                showProducts()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        cartButton.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        showProducts()
    }

    private fun showProducts() {
        val filteredProducts = ProductRepository.products.filter { product ->
            val categoryMatches = selectedCategory == "All" || product.category == selectedCategory
            val searchMatches = product.name.contains(searchText, ignoreCase = true)
            categoryMatches && searchMatches
        }
        adapter.updateProducts(filteredProducts)
    }
}
