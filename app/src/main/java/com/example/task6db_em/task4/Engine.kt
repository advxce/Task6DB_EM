package com.example.task6db_em.task4

class SportEngine : AbstractEngine() {
    override val power: Int = 600
    override fun start() {
        println("SportEngine is starting with power: $power")
    }
}


class HeavyEngine : AbstractEngine() {
    override val power: Int = 400
    override fun start() {
        println("HeavyEngine is starting with power: $power")
    }
}
