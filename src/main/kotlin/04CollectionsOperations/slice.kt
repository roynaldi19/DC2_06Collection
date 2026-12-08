package `04CollectionsOperations`

fun main() {
    val total = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    val slice = total.slice(3..6)  // [4, 5, 6, 7]

    println(slice)
}