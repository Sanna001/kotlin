package edu.ukma.kotlin.practice2

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class OrderStatusTest {

    @Test
    fun `should return false for Pending isFinal`() {
        assertFalse(OrderStatus.Pending.isFinal())
    }

    @Test
    fun `should return false for Processing isFinal`() {
        assertFalse(OrderStatus.Processing(3).isFinal())
    }

    @Test
    fun `should return false for Shipped isFinal`() {
        assertFalse(OrderStatus.Shipped("TRACK123").isFinal())
    }

    @Test
    fun `should return true for Delivered isFinal`() {
        assertTrue(OrderStatus.Delivered.isFinal())
    }

    @Test
    fun `should return true for Cancelled isFinal`() {
        assertTrue(OrderStatus.Cancelled("out of stock").isFinal())
    }

    @Test
    fun `should display message for Pending`() {
        assertEquals(
            "Your order is pending confirmation",
            OrderStatus.Pending.displayMessage()
        )
    }

    @Test
    fun `should display message for Processing with estimated days`() {
        assertEquals(
            "Your order is being processed. Estimated delivery: 3 days",
            OrderStatus.Processing(3).displayMessage()
        )
    }

    @Test
    fun `should display message for Shipped with tracking number`() {
        assertEquals(
            "Your order has been shipped. Tracking number: TRACK123",
            OrderStatus.Shipped("TRACK123").displayMessage()
        )
    }

    @Test
    fun `should display message for Delivered`() {
        assertEquals(
            "Your order has been delivered. Thank you!",
            OrderStatus.Delivered.displayMessage()
        )
    }

    @Test
    fun `should display message for Cancelled with reason`() {
        assertEquals(
            "Your order was cancelled. Reason: out of stock",
            OrderStatus.Cancelled("out of stock").displayMessage()
        )
    }
}
