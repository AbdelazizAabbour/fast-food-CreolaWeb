package model

data class Product(
    val id: Int,
    var name: String,
    var price: Double,
    var stock: Int
) {
    fun isLowStock(threshold: Int = 5) = stock <= threshold
    override fun toString(): String {
        return "[$id] $name | price: %.2f | stock: $stock".format(price)
    }
}
