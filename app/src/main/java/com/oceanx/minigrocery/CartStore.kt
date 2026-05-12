package com.oceanx.minigrocery

object CartStore {
    private val cartItems = mutableListOf<CartItem>()

    fun addProduct(product: Product) {
        val oldItem = cartItems.find { it.product.id == product.id }
        if (oldItem == null) {
            cartItems.add(CartItem(product, 1))
        } else {
            oldItem.quantity++
        }
    }

    fun increase(productId: Int) {
        cartItems.find { it.product.id == productId }?.quantity++
    }

    fun decrease(productId: Int) {
        val item = cartItems.find { it.product.id == productId } ?: return
        item.quantity--
        if (item.quantity <= 0) {
            cartItems.remove(item)
        }
    }

    fun remove(productId: Int) {
        cartItems.removeAll { it.product.id == productId }
    }

    fun items(): List<CartItem> = cartItems

    fun total(): Int {
        return cartItems.sumOf { it.product.price * it.quantity }
    }

    fun clear() {
        cartItems.clear()
    }
}
