package repo

import model.Product
import java.io.File

class Inventory {
    private val items = mutableListOf<Product>()
    private var nextId = 1

    fun addProduct(name: String, price: Double, stock: Int): Product {
        val p = Product(nextId++, name.trim(), price, stock)
        items += p
        return p
    }

    fun findById(id: Int) = items.find { it.id == id }

    fun listAll(): List<Product> = items.toList()

    fun restock(id: Int, amount: Int): Boolean {
        val p = findById(id) ?: return false
        if (amount <= 0) return false
        p.stock += amount
        return true
    }

    fun sell(id: Int, amount: Int): Boolean {
        val p = findById(id) ?: return false
        if (amount <= 0 || p.stock < amount) return false
        p.stock -= amount
        return true
    }

    fun lowStock(threshold: Int = 5) = items.filter { it.isLowStock(threshold) }

    fun exportCsv(path: String) {
        val file = File(path)
        file.parentFile?.mkdirs()
        file.writeText("id,name,price,stock\n")
        items.forEach {
            file.appendText("\${it.id},\${it.name},\${it.price},\${it.stock}\n")
        }
    }
}
