package com.example.task6db_em.task4

class SportCarFactoryImpl(): CarFactory{
    override fun createCar(): AbstractCar {
        return SportCar.Builder()
            .setModel("BMW")
            .setMaxSpeed(300)
            .build()
    }

    override fun createEngine(): AbstractEngine {
        return SportEngine()
    }

}
class HeavyCarFactoryImpl(): CarFactory{
    override fun createCar(): AbstractCar {
        return HeavyCar.Builder()
            .setModel("Volvo")
            .setMaxSpeed(90)
            .setCost(50000)
            .build()
    }

    override fun createEngine(): AbstractEngine {
        return HeavyEngine()
    }

}