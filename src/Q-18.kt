data class Person(val name: String, val age: Int)

fun main() {
    val person1 = Person("Alice", 25)
    println("Original: $person1")

    val person2 = person1.copy(age = 26)
    println("Copied (with new age): $person2")

    val person3 = person1.copy(name = "Bob")
    println("Copied (with new name): $person3")
}
