package com.example.pracapp

class Person(val name: String, var age: Int = 0) {
    //INIT BLOCK
    init{
        println("Person created: $name, $age")
    }

    constructor(name: String) : this(name, age = 17) {
        println("Secondary constructor is called with default age of 17.")
    }

    fun greet() {
        println("Hello there, $name!")
    }

    fun birthday() {
        this.age++
        println("Happy birthday, $name. You are now $age years old!")
    }
}