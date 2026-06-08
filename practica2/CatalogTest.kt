package edu.ukma.kotlin.practice2

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CatalogTest {

    @Test
    fun `should add two prices`() {
        assertEquals(Price(500), Price(200) + Price(300))
    }

    @Test
    fun `should subtract two prices`() {
        assertEquals(Price(100), Price(300) - Price(200))
    }

    @Test
    fun `should scale price by multiplier`() {
        assertEquals(Price(150), Price(100) * 1.5)
    }

    @Test
    fun `should return negative compareTo for smaller price`() {
        assertTrue(Price(100) < Price(200))
    }

    @Test
    fun `should return zero compareTo for equal prices`() {
        assertEquals(0, Price(100).compareTo(Price(100)))
    }

    @Test
    fun `should return positive compareTo for larger price`() {
        assertTrue(Price(200) > Price(100))
    }

    @Test
    fun `should format zero cents as zero dollars`() {
        assertEquals("\$0.00", Price(0).format())
    }

    @Test
    fun `should format cents-only price`() {
        assertEquals("\$0.99", Price(99).format())
    }

    @Test
    fun `should format dollars and cents`() {
        assertEquals("\$29.99", Price(2999).format())
    }

    @Test
    fun `should format whole dollars`() {
        assertEquals("\$10.00", Price(1000).format())
    }

    @Test
    fun `should apply 20 percent tax for ELECTRONICS`() {
        assertEquals(Price(1200), Category.ELECTRONICS.applyTax(Price(1000)))
    }

    @Test
    fun `should apply 5 percent tax for BOOKS`() {
        assertEquals(Price(1050), Category.BOOKS.applyTax(Price(1000)))
    }

    @Test
    fun `should apply 12 percent tax for CLOTHING`() {
        assertEquals(Price(1120), Category.CLOTHING.applyTax(Price(1000)))
    }

    @Test
    fun `should apply 8 percent tax for FOOD`() {
        assertEquals(Price(1080), Category.FOOD.applyTax(Price(1000)))
    }

    @Test
    fun `should use structural equality for Product data class`() {
        val p1 = Product("P001", "Book", Price(1000), Category.BOOKS)
        val p2 = Product("P001", "Book", Price(1000), Category.BOOKS)
        assertEquals(p1, p2)
    }

    @Test
    fun `should parse product from CSV line`() {
        val product = Product.fromCsv("P001,Kotlin in Action,2999,BOOKS")
        assertEquals("P001", product.id)
        assertEquals("Kotlin in Action", product.name)
        assertEquals(Price(2999), product.price)
        assertEquals(Category.BOOKS, product.category)
    }

    @Test
    fun `should parse ELECTRONICS category from CSV`() {
        val product = Product.fromCsv("E001,Laptop,99999,ELECTRONICS")
        assertEquals(Category.ELECTRONICS, product.category)
        assertEquals(Price(99999), product.price)
    }
}
