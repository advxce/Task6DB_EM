package com.example.task6db_em.task4

abstract class AbstractCar {
    abstract val model: String
    abstract val maxSpeed: Int
    abstract val cost: Int
    abstract fun drive()
}