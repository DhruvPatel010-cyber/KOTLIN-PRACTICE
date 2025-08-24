fun main() {
    print("Enter the number of elements: ")
    val n = readln().toInt()

    val numbers = IntArray(n)

    println("Enter $n integers:")
    for (i in numbers.indices) {
        print("Element ${i + 1}: ")
        numbers[i] = readln().toInt()
    }

    var smallCount = 0
    var mediumCount = 0
    var largeCount = 0

    for (num in numbers) {
        when (num) {
            in 1..10 -> smallCount++
            in 11..100 -> mediumCount++
            in 101..Int.MAX_VALUE -> largeCount++
            else -> {} // ignore zero and negative numbers
        }
    }

    println("Small numbers (1–10): $smallCount")
    println("Medium numbers (11–100): $mediumCount")
    println("Large numbers (101+): $largeCount")
}
