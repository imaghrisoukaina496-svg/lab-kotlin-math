fun main() {
    // --- Task 1: Calculs & priorités ---
    val calc1 = 50 + 20 * 10
    println("Calc 1 = $calc1")

    val calc2 = 1 + 2 * 3 + 4 * 5 + 6 * 7 + 8 * 9
    println("Calc 2 = $calc2")

    val calc3 = (1 + 2) * 3 + 4 * 5 + 6 * (7 + 8) * 9
    println("Calc 3 = $calc3")

    val division = 13530.0 / 1.23
    println("Division = $division")

    // --- Task 2: Scores ---
    val s1 = 60
    val s2 = 80
    val s3 = 95

    val total = s1 + s2 + s3
    val avgInt = total / 3
    val avgDouble = total / 3.0

    println("Total score = $total")
    println("Average score (Int) = $avgInt")
    println("Average score (Double) = %.2f".format(avgDouble))

    // --- Task 3: Boost ---
    val multiplier = 5
    val boost = total * multiplier
    val finalScore = total + boost

    println("Score boost = $boost")
    println("Final boosted score = $finalScore")
}
