package edu.ukma.kotlin.practice2

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class QuantityDelegateTest {

    class StockItem(quantity: Int) {
        var quantity: Int by PositiveQuantity(quantity)
    }

    @Test
    fun `should accept valid initial quantity`() {
        assertEquals(5, StockItem(5).quantity)
    }

    @Test
    fun `should throw when initial quantity is zero`() {
        assertThrows<IllegalArgumentException> { StockItem(0) }
    }

    @Test
    fun `should throw when initial quantity is negative`() {
        assertThrows<IllegalArgumentException> { StockItem(-3) }
    }

    @Test
    fun `should accept valid quantity update`() {
        val item = StockItem(5)
        item.quantity = 10
        assertEquals(10, item.quantity)
    }

    @Test
    fun `should throw when updated quantity is zero`() {
        val item = StockItem(5)
        assertThrows<IllegalArgumentException> { item.quantity = 0 }
    }

    @Test
    fun `should throw when updated quantity is negative`() {
        val item = StockItem(5)
        assertThrows<IllegalArgumentException> { item.quantity = -1 }
    }

    @Test
    fun `should leave quantity unchanged after failed update`() {
        val item = StockItem(5)
        assertThrows<IllegalArgumentException> { item.quantity = -1 }
        assertEquals(5, item.quantity)
    }
}
