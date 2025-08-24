import java.io.File

fun main() {
    val file = File("example.txt")
    file.writeText("Hello from Kotlin!") // Create the file with sample text

    println(safeFileRead("example.txt"))
}