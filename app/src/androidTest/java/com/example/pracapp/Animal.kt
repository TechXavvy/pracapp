package com.example.pracapp

//SUPER CLASS
open class Animal {

    //ALLOWS OVERRIDING METHOD IN DIFFERENT CLASS
    open fun makeSound() {
        println("Some generic animal sound.")
    }

    //PRIVATE METHOD ACCESSIBLE ONLY IN THIS CLASS
    private fun heartBeat() {
        println("Animal heartbeat detected.")
    }

    //CAN CALL PRIVATE METHOD INTERNALLY
    fun checkVitals() {
        println("Checking vitals...")
        heartBeat()
    }
}