fun main() {
    println("Enter a paragraph:")
    val text = readLine()!!

    // Convert to lowercase, split into words, and remove punctuation
    val words = text.lowercase().split(" ")

    // Count occurrences using groupingBy + eachCount
    val wordCounts: Map<String, Int> = words.groupingBy { it }.eachCount()

    // Sort by frequency (descending) and take top 5
    val top5 = wordCounts.entries
        .sortedByDescending { it.value }
        .take(5)

    println("Top 5 words:")
    for ((word, count) in top5) {
        println("$word: $count")
    }
}
