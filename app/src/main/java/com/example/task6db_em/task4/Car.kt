package com.example.task6db_em.task4

class SportCar(
    override var model: String,
    override var maxSpeed: Int,
    override var cost: Int = 0
) : AbstractCar() {

    class Builder {
        private var model: String = ""
        private var maxSpeed: Int = 0
        private var cost: Int = 0

        fun setModel(model: String): Builder {
            this.model = model
            return this
        }

        fun setMaxSpeed(speed: Int): Builder {
            this.maxSpeed = speed
            return this
        }

        fun setCost(cost: Int): Builder {
            this.cost = cost
            return this
        }

        fun build(): SportCar {
            return SportCar(model, maxSpeed, cost)
        }
    }

    override fun toString(): String {
        return "SportCar(model='$model', maxSpeed=$maxSpeed, cost=$cost)"
    }

    override fun drive() {
        println("SportCar is driving and is fast")
    }

}

class HeavyCar(
    override var model: String,
    override var maxSpeed: Int,
    override var cost: Int = 0
) : AbstractCar() {

    class Builder {
        private var model: String = ""
        private var maxSpeed: Int = 0
        private var cost: Int = 0

        fun setModel(model: String): Builder {
            this.model = model
            return this
        }

        fun setMaxSpeed(speed: Int): Builder {
            this.maxSpeed = speed
            return this
        }

        fun setCost(cost: Int): Builder {
            this.cost = cost
            return this
        }

        fun build(): HeavyCar {
            return HeavyCar(model, maxSpeed, cost)
        }
    }

    override fun toString(): String {
        return "HeavyCar(model='$model', maxSpeed=$maxSpeed, cost=$cost)"
    }

    override fun drive() {
        println("HeavyCar is driving and is slow + heavy)")
    }

}