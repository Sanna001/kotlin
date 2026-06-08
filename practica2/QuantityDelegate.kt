package edu.ukma.kotlin.practice2

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class PositiveQuantity(initialValue: Int) : ReadWriteProperty<Any?, Int> {
    init {
        if (initialValue<=0){
            throw IllegalArgumentException("Quantity must be positive")
        }
    }
    var currentquantity=initialValue

    override fun getValue(thisRef: Any?, property: KProperty<*>): Int {return currentquantity}
    override fun setValue(thisRef: Any?, property: KProperty<*>, value: Int): Unit {
            if (value <= 0) {
                throw IllegalArgumentException("Quantity must be positive")
            } else {
                currentquantity = value
            }

    }
}
