fun main() {
    println("Enter three numbers:")

    print("First number: ")
    val a = readLine()!!.toInt()

    print("Second number: ")
    val b = readLine()!!.toInt()

    print("Third number: ")
    val c = readLine()!!.toInt()

    val largest = if (a >= b && a >= c) {
        a
    } else if (b >= a && b >= c) {
        b
    } else {
        c
    }

    println("The largest number is: $largest")
}
