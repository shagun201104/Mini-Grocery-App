package com.oceanx.minigrocery

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val onCartChanged: () -> Unit,
    private val onRemoveClicked: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {
    private var items: List<CartItem> = emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateItems(newItems: List<CartItem>) {
        items = newItems.toList()
        notifyDataSetChanged()
    }

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView = itemView.findViewById<TextView>(R.id.cartNameTextView)
        private val priceTextView = itemView.findViewById<TextView>(R.id.cartPriceTextView)
        private val qtyTextView = itemView.findViewById<TextView>(R.id.qtyTextView)
        private val minusButton = itemView.findViewById<Button>(R.id.minusButton)
        private val plusButton = itemView.findViewById<Button>(R.id.plusButton)
        private val removeButton = itemView.findViewById<Button>(R.id.removeButton)

        fun bind(item: CartItem) {
            nameTextView.text = item.product.name
            priceTextView.text = "Rs. ${item.product.price} each"
            qtyTextView.text = item.quantity.toString()

            minusButton.setOnClickListener {
                CartStore.decrease(item.product.id)
                onCartChanged()
            }

            plusButton.setOnClickListener {
                CartStore.increase(item.product.id)
                onCartChanged()
            }

            removeButton.setOnClickListener {
                CartStore.remove(item.product.id)
                onRemoveClicked()
            }
        }
    }
}
