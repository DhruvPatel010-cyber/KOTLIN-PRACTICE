fun main() {
    print("Enter a word: ")
    val word = readLine()!!

    var reversed = ""
    for (i in word.length - 1 downTo 0) {
        reversed += word[i]
    }

    println("Reversed word: $reversed")
}
