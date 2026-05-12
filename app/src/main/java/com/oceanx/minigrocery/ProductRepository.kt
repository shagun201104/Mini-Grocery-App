package com.oceanx.minigrocery

object ProductRepository {
    val products = listOf(
        Product(1, "Amul Milk", "Dairy", 32, R.drawable.img_milk),
        Product(2, "Brown Bread", "Bakery", 45, R.drawable.img_bread),
        Product(3, "Fresh Apple", "Fruits", 120, R.drawable.img_apple),
        Product(4, "Banana", "Fruits", 60, R.drawable.img_banana),
        Product(5, "Tomato", "Vegetables", 40, R.drawable.img_tomato),
        Product(6, "Potato", "Vegetables", 35, R.drawable.img_potato),
        Product(7, "Basmati Rice", "Grocery", 180, R.drawable.img_rice),
        Product(8, "Sunflower Oil", "Grocery", 155, R.drawable.img_oil),
        Product(9, "Curd", "Dairy", 40, R.drawable.img_curd),
        Product(10, "Eggs Pack", "Breakfast", 70, R.drawable.img_eggs)
    )

    val categories = listOf("All", "Dairy", "Fruits", "Vegetables", "Grocery", "Bakery", "Breakfast")
}
