
data class Student(val name: String, val percentage: Double)

fun main() {

    // 1. Mutable and Read-only Collections

    println("----- LIST -----")
    val list = listOf(10, 20, 30)
    println("Read-only List: $list")

    val mList = mutableListOf(10, 20, 30)
    mList.add(40)
    mList.remove(20)
    println("Mutable List: $mList")
    println("Contains 10: ${mList.contains(10)}")

    println("\n----- SET -----")
    val set = setOf(1, 2, 3)
    println("Read-only Set: $set")

    val mSet = mutableSetOf(1, 2, 3)
    mSet.add(4)
    mSet.remove(2)
    println("Mutable Set: $mSet")
    println("Contains 3: ${mSet.contains(3)}")

    println("\n----- MAP -----")
    val map = mapOf(1 to "A", 2 to "B")
    println("Read-only Map: $map")

    val mMap = mutableMapOf(1 to "A", 2 to "B")
    mMap[3] = "C"
    mMap.remove(1)
    println("Mutable Map: $mMap")
    println("Get value: ${mMap[2]}")

    // 2. Map, Filter and Reduce

    println("\n----- FUNCTIONAL TRANSFORMATIONS -----")

    val numbers = listOf(1, 2, 3, 4, 5)

    val doubled = numbers.map { it * 2 }
    println("Map: $doubled")

    val filtered = numbers.filter { it > 2 }
    println("Filter: $filtered")

    val total = numbers.reduce { a, b -> a + b }
    println("Reduce: $total")

    // 3. Sorting and Grouping Students

    println("\n----- SORTING AND GROUPING -----")

    val students = listOf(
        Student("Aman", 85.0),
        Student("Rahul", 70.0),
        Student("Karan", 90.0),
        Student("Rohit", 70.0)
    )

    val sorted = students.sortedByDescending { it.percentage }

    println("Students Sorted by Percentage:")
    sorted.forEach {
        println("${it.name} - ${it.percentage}%")
    }

    val grouped = students.groupBy { it.percentage }

    println("\nStudents Grouped by Percentage:")
    println(grouped)
}
