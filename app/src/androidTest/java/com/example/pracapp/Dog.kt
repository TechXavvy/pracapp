package com.example.pracapp

class Dog : Animal() {
    override fun makeSound() {
        super.makeSound()
        println("Dog barks.")
    }
}