import java.time.LocalDate
import java.time.Month
import kotlin.random.Random

enum class CostType(val costType: String) {
    REFUELING("Tankowanie"),
    SERVICE("Serwis"),
    PARKING("Parking"),
    INSURANCE("Ubezpieczenie"),
    TICKET("Mandat")
}

data class Cost(
    val type: CostType,
    val date: LocalDate,
    val amount: Int
)

object DataProvider {
    val generalCosts = List(5) {
        Cost(
            CostType.values()[Random.nextInt(CostType.values().size)],
            LocalDate.of(
                2025,
                Random.nextInt(1, 13),
                Random.nextInt(1, 28)
            ),
            Random.nextInt(5000)
        )
    }
}

// Zad 1
fun groupedCostMap(costs: List<Cost>): Map<Month, List<Cost>> =
    costs
        .groupBy { it.date.month }
        .toSortedMap()

// Zad 2
fun printCosts(costs: List<Cost>) {
    costs
        .groupBy { it.date.month }
        .toSortedMap()
        .forEach { (month, monthCosts) ->
            println(month)

            monthCosts
                .sortedBy { it.date }
                .forEach {
                    println(
                        "%02d %s %d zł".format(
                            it.date.dayOfMonth,
                            it.type.name,
                            it.amount
                        )
                    )
                }
        }
}

// Zad 3
sealed class MonthlyCostStatus {
    data object NoCosts : MonthlyCostStatus()
    data class WithinLimit(val total: Int) : MonthlyCostStatus()
    data class OverLimit(
        val total: Int,
        val exceededBy: Int
    ) : MonthlyCostStatus()
}

fun classifyMonthlyCosts(
    costs: List<Cost>,
    month: Month,
    limit: Int
): MonthlyCostStatus {

    val total = costs
        .filter { it.date.month == month }
        .sumOf { it.amount }

    return when {
        total == 0 -> MonthlyCostStatus.NoCosts
        total <= limit -> MonthlyCostStatus.WithinLimit(total)
        else -> MonthlyCostStatus.OverLimit(
            total,
            total - limit
        )
    }
}

// Zad 4
interface CostFormatter {
    fun format(cost: Cost): String
}

object PlCostFormatter : CostFormatter {
    override fun format(cost: Cost): String =
        "%02d %s %d zł".format(
            cost.date.dayOfMonth,
            cost.type.name,
            cost.amount
        )
}

fun formatCosts(
    costs: List<Cost>,
    formatter: CostFormatter
): String =
    costs
        .sortedBy { it.date }
        .joinToString("\n") {
            formatter.format(it)
        }

fun main() {

    println(groupedCostMap(DataProvider.generalCosts))

    println("\n-----")

    printCosts(DataProvider.generalCosts)

    println("\n-----")

    val costs = listOf(
        Cost(CostType.REFUELING,
            LocalDate.of(2025,1,10),300),
        Cost(CostType.PARKING,
            LocalDate.of(2025,1,12),50),
        Cost(CostType.SERVICE,
            LocalDate.of(2025,2,4),1200)
    )

    println(
        classifyMonthlyCosts(
            costs,
            Month.JANUARY,
            400
        )
    )

    println(
        classifyMonthlyCosts(
            costs,
            Month.FEBRUARY,
            1000
        )
    )

    println(
        classifyMonthlyCosts(
            costs,
            Month.MARCH,
            500
        )
    )

    println("\n-----")

    println(
        formatCosts(
            listOf(
                Cost(
                    CostType.PARKING,
                    LocalDate.of(2025,1,15),
                    30
                ),
                Cost(
                    CostType.SERVICE,
                    LocalDate.of(2025,1,5),
                    900
                )
            ),
            PlCostFormatter
        )
    )
}