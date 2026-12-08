package `04CollectionsOperations`

fun main() {
    val numberList = listOf(1, 2, 3, 4, 5, 6)
    val take = numberList.take(3)  // [1, 2, 3]
    println(take)
    val take2 = numberList.takeLast(3)  // [4, 5, 6]
    println(take2)
}