fun main() {
    println("Simple Kotlin Calculator (type 'exit' to quit)")

    while (true) {
        print("> ")
        val input = readLine()!!.trim()
        if (input.lowercase() == "exit") break
        if (input.isEmpty()) continue

        // Split by spaces
        val tokens = input.split(" ").toMutableList()

        // First handle * and /
        var i = 0
        while (i < tokens.size) {
            if (tokens[i] == "*" || tokens[i] == "/") {
                val left = tokens[i - 1].toDouble()
                val right = tokens[i + 1].toDouble()
                val result = when (tokens[i]) {
                    "*" -> left * right
                    "/" -> left / right
                    else -> 0.0
                }
                tokens[i - 1] = result.toString()
                tokens.removeAt(i)   // remove operator
                tokens.removeAt(i)   // remove right operand
                i--
            }
            i++
        }

        // Then handle + and -
        i = 0
        while (i < tokens.size) {
            if (tokens[i] == "+" || tokens[i] == "-") {
                val left = tokens[i - 1].toDouble()
                val right = tokens[i + 1].toDouble()
                val result = when (tokens[i]) {
                    "+" -> left + right
                    "-" -> left - right
                    else -> 0.0
                }
                tokens[i - 1] = result.toString()
                tokens.removeAt(i)   // remove operator
                tokens.removeAt(i)   // remove right operand
                i--
            }
            i++
        }

        println(tokens[0]) // final result
    }
}
