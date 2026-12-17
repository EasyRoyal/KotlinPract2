package ru.mirea.belenkov.module2

const val GLASS_ML = 250
const val DAILY_GOAL_ML = 1500
const val FREE_DELIVERY_THRESHOLD = 500

data class WaterState(val waterCount: Int = 100, val consecutiveDays: Int = 0) {
    fun addGlass() = copy(waterCount = waterCount + GLASS_ML)
    fun finishDay() = WaterState(0,
        if (waterCount >= DAILY_GOAL_ML) consecutiveDays + 1 else 0)
}
data class Product(val id: Int, val name: String, val price: Int)
data class Cart(val products: List<Product>, val nextId: Int) {
    val total: Int get() = products.sumOf { it.price }
    val freeDelivery: Boolean get() = total > FREE_DELIVERY_THRESHOLD
    fun add(price: Int) = Cart(
        products + Product(nextId, "Товар #${nextId + 1}", price), nextId + 1
    )
    fun removeLast() = copy(products = products.dropLast(1))
    companion object {
        fun initial() = Cart(listOf(
            Product(0, "Товар #1", 100), Product(1, "Товар #2", 150),
            Product(2, "Товар #3", 56)
        ), 3)
    }
}
