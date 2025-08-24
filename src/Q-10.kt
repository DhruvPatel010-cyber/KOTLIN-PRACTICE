fun main() {
    // Create a list of numbers
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    println("Even numbers:")

    for (num in numbers) {
        if (num % 2 == 0) {
            println(num)
        }
    }
}
