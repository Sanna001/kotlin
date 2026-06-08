package edu.ukma.kotlin.practice2
import kotlin.math.roundToLong
@JvmInline
value class Price(val cents: Long) {
    operator fun plus(other: Price): Price = Price(this.cents+other.cents)
    operator fun minus(other: Price): Price = Price(this.cents-other.cents)
    operator fun times(multiplier: Double): Price {
        val newcent = (this.cents*multiplier).roundToLong()
        return Price(newcent)
    }
    operator fun compareTo(other: Price): Int = this.cents.compareTo(other.cents)
    fun format(): String = String.format("$%.2f", this.cents/100.0)
}

enum class Category(val displayName: String, val taxRate: Double) {
    ELECTRONICS("Electronics", 0.20),
    BOOKS("Books", 0.05),
    CLOTHING("Clothing", 0.12),
    FOOD("Food", 0.08);

    fun applyTax(price: Price): Price {
        val sumoftax = price*taxRate
        return sumoftax+price
    }
}

data class Product(
    val id: String,
    val name: String,
    val price: Price,
    val category: Category,
) {
    companion object {
        fun fromCsv(line: String): Product {
            val parts=line.split(",")
            val priceobj=Price(parts[2].toLong())
            val typecatagory= Category.valueOf(parts[3])
            return Product(parts[0],parts[1], priceobj, typecatagory)

        }
    }
}
