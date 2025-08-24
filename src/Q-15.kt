fun main() {
    val greeting: String by lazy {
        println("Loading greeting...")
        "Hello, welcome to Kotlin! 👋"
    }

    println("Program started")

    println("Accessing greeting for the first time:")
    println(greeting)

    println("Accessing greeting again:")
    println(greeting)
}
