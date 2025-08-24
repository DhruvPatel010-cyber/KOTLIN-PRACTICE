// Sealed class hierarchy
sealed class Result

class Success(val message: String) : Result()
class Error(val error: String) : Result()

fun main() {
    val result1: Result = Success("Data loaded successfully")
    val result2: Result = Error("Network error")

    // Handle results using when
    fun handle(result: Result) {
        when (result) {
            is Success -> println("Success: ${result.message}")
            is Error -> println("Error: ${result.error}")
        }
    }

    handle(result1)
    handle(result2)
}
