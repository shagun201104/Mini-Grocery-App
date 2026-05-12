package com.oceanx.minigrocery

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private var products: List<Product>,
    private val onAddClicked: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(products[position])
    }

    override fun getItemCount(): Int = products.size

    fun updateProducts(newProducts: List<Product>) {
        products = newProducts
        notifyDataSetChanged()
    }

    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val productImageView = itemView.findViewById<ImageView>(R.id.productImageView)
        private val nameTextView = itemView.findViewById<TextView>(R.id.productNameTextView)
        private val categoryTextView = itemView.findViewById<TextView>(R.id.productCategoryTextView)
        private val priceTextView = itemView.findViewById<TextView>(R.id.productPriceTextView)
        private val addButton = itemView.findViewById<Button>(R.id.addButton)

        fun bind(product: Product) {
            productImageView.setImageResource(product.imageRes)
            nameTextView.text = product.name
            categoryTextView.text = product.category
            priceTextView.text = "Rs. ${product.price}"
            addButton.setOnClickListener { onAddClicked(product) }
        }
    }
}
