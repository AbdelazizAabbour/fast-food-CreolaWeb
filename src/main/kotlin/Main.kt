import model.Product
import repo.Inventory
import java.util.Scanner
import kotlin.system.exitProcess

fun main() {
    val inv = Inventory()
    val sc = Scanner(System.`in`)

  
    inv.addProduct("Burger", 25.0, 20)
    inv.addProduct("Fries", 10.0, 30)
    inv.addProduct("Soda", 6.0, 50)
    inv.addProduct("Chicken Nuggets", 18.0, 15)
    inv.addProduct("Ice Cream", 8.0, 8)

    println("=== FastFood Inventory Management ===")
    while (true) {
        println()
        println("Choose an option:")
        println("1) List inventory")
        println("2) Add product")
        println("3) Restock product")
        println("4) Sell product")
        println("5) Low-stock report")
        println("6) Export CSV")
        println("0) Exit")
        print("> ")
        val line = sc.nextLine().trim()
        when (line) {
            "1" -> {
                val list = inv.listAll()
                if (list.isEmpty()) {
                    println("No products yet.")
                } else {
                    println("Inventory:")
                    list.forEach { println(it) }
                }
            }
            "2" -> {
                print("Name: ")
                val name = sc.nextLine()
                print("Price: ")
                val price = sc.nextLine().toDoubleOrNull() ?: run {
                    println("Invalid price"); continue
                }
                print("Stock: ")
                val stock = sc.nextLine().toIntOrNull() ?: run {
                    println("Invalid stock"); continue
                }
                val p = inv.addProduct(name, price, stock)
                println("Added: \$p")
            }
            "3" -> {
                print("Product id: ")
                val id = sc.nextLine().toIntOrNull() ?: run { println("Invalid id"); continue }
                print("Amount to add: ")
                val amt = sc.nextLine().toIntOrNull() ?: run { println("Invalid amount"); continue }
                if (inv.restock(id, amt)) println("Restocked ok.") else println("Restock failed.")
            }
            "4" -> {
                print("Product id: ")
                val id = sc.nextLine().toIntOrNull() ?: run { println("Invalid id"); continue }
                print("Amount to sell: ")
                val amt = sc.nextLine().toIntOrNull() ?: run { println("Invalid amount"); continue }
                if (inv.sell(id, amt)) println("Sale recorded.") else println("Sale failed (not enough stock or bad id)." )
            }
            "5" -> {
                print("Low stock threshold (default 5): ")
                val thr = sc.nextLine().toIntOrNull() ?: 5
                val low = inv.lowStock(thr)
                if (low.isEmpty()) println("No low-stock items.") else {
                    println("Low-stock items:")
                    low.forEach { println(it) }
                }
            }
            "6" -> {
                print("Export path (e.g. ./out/inventory.csv): ")
                val path = sc.nextLine().trim()
                if (path.isEmpty()) {
                    println("Invalid path"); continue
                }
                try {
                    inv.exportCsv(path)
                    println("Exported to \$path")
                } catch (e: Exception) {
                    println("Export failed: \${e.message}")
                }
            }
            "0" -> {
                println("Goodbye!")
                exitProcess(0)
            }
            else -> println("Unknown option")
        }
    }
}
