package edu.ukma.kotlin.practice2

sealed class OrderStatus {
    data object Pending : OrderStatus()
    data class Processing(val estimatedDays: Int) : OrderStatus()
    data class Shipped(val trackingNumber: String) : OrderStatus()
    data object Delivered : OrderStatus()
    data class Cancelled(val reason: String) : OrderStatus()
}

fun OrderStatus.isFinal(): Boolean {
    val status = when (this) {
        OrderStatus.Pending->false
        is OrderStatus.Shipped->false
        is OrderStatus.Processing->false
        OrderStatus.Delivered->true
        is OrderStatus.Cancelled->true
    }
    return status
}

fun OrderStatus.displayMessage(): String {

    val backmessage = when(this){
        OrderStatus.Pending -> "Your order is pending confirmation"
        is OrderStatus.Shipped -> "Your order has been shipped. Tracking number: ${trackingNumber}"
        is OrderStatus.Processing -> "Your order is being processed. Estimated delivery: ${estimatedDays} days"
        OrderStatus.Delivered -> "Your order has been delivered. Thank you!"
        is OrderStatus.Cancelled -> "Your order was cancelled. Reason: ${reason}"
    }
    return backmessage
}
