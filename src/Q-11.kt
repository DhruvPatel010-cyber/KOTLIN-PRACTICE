fun main() {
    val numbers = (1..5).toList()   // makes a list [1, 2, 3, 4, 5]

    val squares = numbers.map { it * it }  // square each number

    println("Numbers: $numbers")
    println("Squares: $squares")
}
