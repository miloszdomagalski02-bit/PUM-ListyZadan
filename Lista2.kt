data class UserInput(val name: String?, val email: String?, val age: String?)

data class UserProfile(
    var name: String = "",
    var email: String = "",
    var age: Int = 0,
    var isAdult: Boolean = false
)

// Zad 1
fun buildProfile(input: UserInput?, logs: MutableList<String>): UserProfile? =
    input?.let {
        val name = it.name?.trim()
            ?: return logs.also { it.add("Name is null") }.run { null }

        if (name.length < 3) {
            logs.add("Name too short")
            return null
        }

        val email = it.email?.trim()?.lowercase()
            ?: return logs.also { it.add("Email is null") }.run { null }

        if (!email.contains("@")) {
            logs.add("Invalid email")
            return null
        }

        val age = it.age?.toIntOrNull()
            ?: return logs.also { it.add("Age is not a number") }.run { null }

        UserProfile().apply {
            this.name = name
            this.email = email
            this.age = age
            isAdult = age >= 18
        }.also {
            logs.add("Profile created for $email")
        }
    } ?: run {
        logs.add("Input is null")
        null
    }

// Zad 2
val <T> List<T>.head: T
    get() = first()

val <T> List<T>.tail: List<T>
    get() = drop(1)

// Zad 3
fun <A> isSorted(lst: List<A>, order: (A, A) -> Boolean): Boolean {
    for (i in 0 until lst.size - 1) {
        if (!order(lst[i], lst[i + 1])) return false
    }
    return true
}

// Zad 4
fun safeParseAndClassify(input: String?): String {
    val number = input?.takeIf { it.isNotBlank() }?.toIntOrNull()
        ?: return "BRAK_DANYCH"

    return if (number % 2 == 0) "PARZYSTA" else "NIEPARZYSTA"
}

// Zad 5
fun check(N: Int, list: List<Int>): Int {
    for (i in N until list.size) {
        val current = list[i]
        val preamble = list.subList(i - N, i)

        var found = false

        for (j in preamble.indices) {
            for (k in j + 1 until preamble.size) {
                if (preamble[j] + preamble[k] == current) {
                    found = true
                }
            }
        }

        if (!found) return current
    }

    return -1
}