package `04CollectionsOperations`

fun main() {
    val total = listOf(1, 2, 1, 3, 4, 5, 2, 3, 4, 5)
    val distinct = total.distinct()  // [1, 2, 3, 4, 5]

    println(distinct)
}