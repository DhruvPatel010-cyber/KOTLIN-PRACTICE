// Extension function for Int
fun Int.isPositive(): Boolean {
    return this > 0
}

fun main() {
    val a = 10
    val b = -5
    val c = 0

    println("$a is positive? ${a.isPositive()}")
    println("$b is positive? ${b.isPositive()}")
    println("$c is positive? ${c.isPositive()}")
}
