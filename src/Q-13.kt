open class Animal {
    open fun sound(){
        println("Animal makes sound")
    }
}
class Dog : Animal() {
    override fun sound(){
        println("Dog makes sound woof")
    }
}

class Cat : Animal() {
    override fun sound(){
        println("Cat makes sound meow")
    }
}

fun main() {
    val dog = Dog()
    val cat = Cat()

    dog.sound()
    cat.sound()
}