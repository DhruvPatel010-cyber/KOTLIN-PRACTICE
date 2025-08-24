import java.io.File

fun safeFileRead(path: String?): String {
    // If path is null, return default message
    val filePath = path ?: return "No file path provided."

    // Try reading the file, handle if it doesn't exist
    val file = File(filePath)
    return if (file.exists()) {
        file.readText()
    } else {
        "File not found at: $filePath"
    }
}

fun main() {
    // Example 1: Null path
    println(safeFileRead(null))

    // Example 2: Non-existent file
    println(safeFileRead("missing.txt"))

    // Example 3: Existing file
    println(safeFileRead("example.txt"))
}
