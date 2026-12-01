import java.io.File

fun main() {
    val input = File("inputs/Day01.txt").readText()

    // Parse and count once, then sort once; both parts reuse the result.
    val sorted = countIds(input).entries.sortedBy { it.value }

    println(productOfIds(sorted.takeLast(3)))
    println(productOfIds(sorted.take(3)))
}

fun part1(input: String): Long =
    productOfIds(countIds(input).entries.sortedByDescending { it.value }.take(3))

fun part2(input: String): Long =
    productOfIds(countIds(input).entries.sortedBy { it.value }.take(3))

/** Counts occurrences of each ID, ignoring blank lines and stray whitespace (e.g. "\r"). */
private fun countIds(input: String): Map<Int, Int> =
    input.lineSequence()
        .map(String::trim)
        .filter(String::isNotEmpty)
        .groupingBy(String::toInt)
        .eachCount()

private fun productOfIds(entries: List<Map.Entry<Int, Int>>): Long =
    entries.fold(1L) { acc, e -> acc * e.key }
