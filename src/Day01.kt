fun main() {
    fun part1(input: List<String>): Map<String, Int> {
        return input.groupingBy { it }.eachCount().toList().sortedByDescending { (key, value) -> value }.toMap()
    }

    fun part2(input: List<String>): Map<String, Int> {
        return input.groupingBy { it }.eachCount().toList().sortedBy { (key, value) -> value }.toMap()
    }

    // Test if implementation meets criteria from the description, like:
//    check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01.txt` file:
    val part1Input = readInput("Day01")
    val part2Input = readInput("Day01-part2")
    part1(part1Input).println()
    part2(part2Input).println()

}
