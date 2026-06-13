data class StudentScore(val name: String, val subject: String, val score: Int)

// Zad 1
fun findDuplicates(lst: List<Int>): List<Int> =
    lst.groupingBy { it }
        .eachCount()
        .filter { it.value > 1 }
        .keys
        .sorted()

// Zad 2
fun addToBoolean(): Map<Int, Boolean> =
    (1..20).associateWith { it % 2 == 0 }

// Zad 3
fun suma(a: List<Int>): Int =
    a.filter { it > 0 }.sum()

// Zad 4
fun countElements(lst: List<List<String>>): Map<String, Int> =
    lst.flatten()
        .groupingBy { it }
        .eachCount()

// Zad 5
fun evenPositiveSquare(lst: List<Int>): List<Int> =
    lst.withIndex()
        .filter { it.index % 2 == 1 && it.value > 0 }
        .map { it.value * it.value }

// Zad 6
fun perm(lst: List<Int>): List<List<Int>> =
    if (lst.size <= 1) listOf(lst)
    else lst.flatMap { element ->
        perm(lst - element).map { listOf(element) + it }
    }

// Zad 7
fun srt(lst: List<String>): List<Pair<String, List<String>>> =
    lst.filter { it.length % 2 == 0 }
        .groupBy { it.first().toString() }
        .toList()
        .sortedBy { it.first }

// Zad 8
fun convert(word: String): String {
    val map = mapOf(
        'a' to "2", 'b' to "22", 'c' to "222",
        'd' to "3", 'e' to "33", 'f' to "333",
        'g' to "4", 'h' to "44", 'i' to "444",
        'j' to "5", 'k' to "55", 'l' to "555",
        'm' to "6", 'n' to "66", 'o' to "666",
        'p' to "7", 'q' to "77", 'r' to "777", 's' to "7777",
        't' to "8", 'u' to "88", 'v' to "888",
        'w' to "9", 'x' to "99", 'y' to "999", 'z' to "9999"
    )

    return word.lowercase().map { map[it] ?: "" }.joinToString("")
}

// Zad 9
fun analyzeResults(
    students: List<StudentScore>
): Triple<
        Map<String, List<StudentScore>>,
        List<StudentScore>,
        List<String>
        > {

    val passed = students
        .filter { it.score >= 50 }
        .groupBy { it.subject }

    val failed = students
        .filter { it.score < 50 }

    val allPassed = students
        .groupBy { it.subject }
        .filter { (_, scores) ->
            scores.all { it.score >= 50 }
        }
        .keys
        .toList()

    return Triple(passed, failed, allPassed)
}

// Zad 10
data class Point(val x: Int, val y: Int) {

    operator fun plus(other: Point) =
        Point(x + other.x, y + other.y)

    operator fun plus(value: Int) =
        Point(x + value, y + value)

    operator fun minus(other: Point) =
        Point(x - other.x, y - other.y)

    operator fun times(other: Point) =
        Point(x * other.x, y * other.y)

    operator fun inc() =
        Point(x + 1, y + 1)

    operator fun dec() =
        Point(x - 1, y - 1)

    operator fun not() =
        Point(-x, -y)
}

fun main() {

    println(findDuplicates(listOf(0,1,1,1,4,4,4,9,3,3,3,3)))

    println(addToBoolean())

    println(suma(listOf(1,-4,12,0,-3,29,-150)))

    println(
        countElements(
            listOf(
                listOf("a","b","c"),
                listOf("c","d","f"),
                listOf("d","f","g")
            )
        )
    )

    println(
        evenPositiveSquare(
            listOf(1,2,3,5,-6,-1,-1,2,3)
        )
    )

    println(perm(listOf(1,2,3)))

    println(
        srt(
            listOf(
                "cherry",
                "blueberry",
                "citrus",
                "apple",
                "apricot",
                "banana",
                "coconut"
            )
        )
    )

    println(convert("franek"))

    val students = listOf(
        StudentScore("Alice", "Math", 78),
        StudentScore("Bob", "Math", 45),
        StudentScore("Charlie", "Physics", 92),
        StudentScore("Dave", "Physics", 55),
        StudentScore("Eve", "Physics", 40),
        StudentScore("Frank", "CS", 60),
        StudentScore("Grace", "CS", 80)
    )

    println(analyzeResults(students))

    var p1 = Point(1,1)
    val p2 = Point(2,2)

    println(p1 + p2)
    println(p1 + 1)
    println(p1 - p2)
    println(p1 * p2)
    println(p1++)
    println(p1--)
    println(!p1)
}