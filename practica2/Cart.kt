package edu.ukma.kotlin.practice2

class Cart {
    private val _items = mutableListOf<Product>()
    val items: List<Product> get() = _items

    operator fun plusAssign(product: Product): Unit {
        _items.add(product)
    }
    operator fun get(index: Int): Product = _items[index]
    operator fun contains(product: Product): Boolean {
        if (product in _items){
            return true
        } else {return false}
    }

    val size: Int get() = _items.size

    fun checkout(): OrderSummary = OrderSummary(items.toList())
}

infix fun Price.discountedBy(percent: Int): Price {
    val discountamount= this.cents*percent/100
    return Price(this.cents-discountamount)
}

fun Cart.applyDiscount(percent: Int): Price {
    val sumofprice=items.sumOf{it.price.cents} // сума цін товарів які є в кошику
    val totalPrice=Price(sumofprice) // тут сума уже з податком
    return totalPrice discountedBy percent // шоб не ігнорувало поняття знижке як я вкрала зпопередньо функції того я пишу назву її і і чому воно має повертати (в процентах)
}

class OrderSummary(val items: List<Product>) {
    val total: Price by lazy {
        Price(items.sumOf{it.price.cents})

    } // by lazy-код буде виконуватись один раз
    val receipt: String by lazy {
        buildString {
            append(
                """
                === Order Summary ===
                """.trimIndent()
            )
            items.forEachIndexed { index, product -> appendLine("${index + 1}. ${product.name} - ${product.price.format()}") }

            append(
                """
            --------------------
            Total: ${total.format()}
            Items: ${items.size}
        """.trimIndent()

            )
        }
    }

    operator fun component1(): Price = total
    operator fun component2(): Int = items.size
    operator fun component3(): Product? = items.maxByOrNull { it.price.cents }
}
