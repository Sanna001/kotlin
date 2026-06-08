package edu.ukma.kotlin.practice2

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class CartTest {

    private val kotlinBook = Product("P001", "Kotlin in Action", Price(2999), Category.BOOKS)
    private val cleanCode = Product("P002", "Clean Code", Price(3499), Category.BOOKS)
    private val laptop = Product("E001", "Laptop", Price(99999), Category.ELECTRONICS)

    @Test
    fun `should add product to cart`() {
        val cart = Cart()
        cart += kotlinBook
        assertEquals(1, cart.size)
    }

    @Test
    fun `should add multiple products to cart`() {
        val cart = Cart()
        cart += kotlinBook
        cart += cleanCode
        assertEquals(2, cart.size)
    }

    @Test
    fun `should return product at index`() {
        val cart = Cart()
        cart += kotlinBook
        assertEquals(kotlinBook, cart[0])
    }

    @Test
    fun `should return true when product is in cart`() {
        val cart = Cart()
        cart += kotlinBook
        assertTrue(kotlinBook in cart)
    }

    @Test
    fun `should return false when product is not in cart`() {
        val cart = Cart()
        assertFalse(laptop in cart)
    }

    @Test
    fun `should compute checkout total as sum of all prices`() {
        val cart = Cart()
        cart += kotlinBook
        cart += cleanCode
        assertEquals(Price(2999 + 3499), cart.checkout().total)
    }

    @Test
    fun `should compute checkout total for single item`() {
        val cart = Cart()
        cart += laptop
        assertEquals(Price(99999), cart.checkout().total)
    }

    @Test
    fun `should include product names in receipt`() {
        val cart = Cart()
        cart += kotlinBook
        cart += cleanCode
        val receipt = cart.checkout().receipt
        assertTrue(receipt.contains("Kotlin in Action"))
        assertTrue(receipt.contains("Clean Code"))
    }

    @Test
    fun `should include formatted price in receipt`() {
        val cart = Cart()
        cart += kotlinBook
        val receipt = cart.checkout().receipt
        assertTrue(receipt.contains("\$29.99"))
    }

    @Test
    fun `should reduce price by percent using discountedBy`() {
        assertEquals(Price(900), Price(1000) discountedBy 10)
    }

    @Test
    fun `should return original price when discountedBy 0 percent`() {
        assertEquals(Price(1000), Price(1000) discountedBy 0)
    }

    @Test
    fun `should reduce price by 25 percent using discountedBy`() {
        assertEquals(Price(750), Price(1000) discountedBy 25)
    }

    @Test
    fun `should apply discount to cart total`() {
        val cart = Cart()
        cart += kotlinBook
        cart += cleanCode
        val expected = Price(2999 + 3499) discountedBy 10
        assertEquals(expected, cart.applyDiscount(10))
    }

    @Test
    fun `should return full total when discount is 0 percent`() {
        val cart = Cart()
        cart += kotlinBook
        assertEquals(Price(2999), cart.applyDiscount(0))
    }

    @Test
    fun `should destructure checkout to total`() {
        val cart = Cart()
        cart += kotlinBook
        cart += cleanCode
        val (total, _, _) = cart.checkout()
        assertEquals(Price(2999 + 3499), total)
    }

    @Test
    fun `should destructure checkout to item count`() {
        val cart = Cart()
        cart += kotlinBook
        cart += cleanCode
        val (_, count, _) = cart.checkout()
        assertEquals(2, count)
    }

    @Test
    fun `should destructure checkout to most expensive product`() {
        val cart = Cart()
        cart += kotlinBook
        cart += cleanCode
        cart += laptop
        val (_, _, mostExpensive) = cart.checkout()
        assertEquals(laptop, mostExpensive)
    }
}
