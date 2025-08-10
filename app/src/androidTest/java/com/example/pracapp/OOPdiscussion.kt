package com.example.pracapp

fun main() {
    /*val person = Person(name = "Xavier", age = 21)

    person.greet()
    person.birthday()*/

    /*val dog = Dog()
    dog.makeSound()
    dog.checkVitals()*/

    //COMPILE TIME POLYMORPHISM
    /*val calculator = Calculator()
    val sum = calculator.add(a = 8.5, b = 1.4)
    println("Sum: $sum")*/

    //RUN TIME POLYMORPHISM
    /*val dog = Dog()
    val cat = Cat()

    dog.makeSound()
    cat.makeSound()*/

    /*val rat = Rat()
    rat.walk()
    rat.squeak()
    rat.checkVitals()*/

    /*val car = Car()
    car.start()
    car.drive()
    car.stop()
    car.setCarName(name = "Vroomie")
    car.sayName()*/

    val user = User(id = 1, name = "Xavier", email = "xav@gmail.com")
    println(user.id)
    println(user.name)
    println(user.email)

    val usercopy = user.copy(name = "James")
    println(usercopy.id)
    println(usercopy.name)
    println(usercopy.email)

    val (id, name, email) = user
    println(id)
    println(name)
    println(email)
}