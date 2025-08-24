fun main() {
    print("Enter a word: ")
    val word = readLine()!!

    val reversed = word.reversed()

    if (word == reversed) {
        println("$word is a palindrome")
    } else {
        println("$word is not a palindrome")
    }
}
