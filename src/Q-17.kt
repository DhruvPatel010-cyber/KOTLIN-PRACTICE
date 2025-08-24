class Box<T>(private val content: T) {
    fun getContent(): T {
        return content
    }
}

fun main() {
    val intBox = Box(42)
    println("Int box contains: ${intBox.getContent()}")

    val stringBox = Box("Hello, Generics!")
    println("String box contains: ${stringBox.getContent()}")
}
