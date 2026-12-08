package `04CollectionsOperations`

fun main() {
    val numberList = listOf(1, 2, 3, 4, 5, 6)
    val drop = numberList.drop(3)  // [4, 5, 6]
    println(drop)
    val drop2 = numberList.dropLast(3)  // [4, 5, 6]
    println(drop2)
}