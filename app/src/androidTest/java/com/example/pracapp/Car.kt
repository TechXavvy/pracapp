package com.example.pracapp

class Car : Drivable {
    private var name : String = ""
    override fun start() {
        println("Car is starting.")
    }

    override fun stop() {
        println("Car has stopped.")
    }

    override fun setCarName(name: String) {
        println("Car name is $name.")
        this.name = name
    }

    fun sayName() {
        println("This car is named: $name")
    }

    fun drive() {
        println("Car is driving.")
    }
}