package com.example.pracapp

class Cat : Animal() {
    override fun makeSound() {
        super.makeSound()
        println("Cat meows.")
    }
}