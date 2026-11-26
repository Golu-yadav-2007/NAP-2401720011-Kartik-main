
fun main() {

    // 1. Nullable and Non-nullable Variables

    var name: String? = "Kartik"
    var course: String = "Kotlin"

    println("Nullable Name: $name")
    println("Non-nullable Course: $course")

    name = null
    println("Name after assigning null: $name")

    // 2. Safe Call Operator (?.)

    val student: String? = "Kartik"
    println("Student Name Length: ${student?.length}")

    val emptyStudent: String? = null
    println("Empty Student Length: ${emptyStudent?.length}")

    // 3. Elvis Operator (?:)

    val city: String? = null
    val result = city ?: "Rewari"

    println("City: $result")

    // 4. Not-null Assertion (!!) with try-catch

    val college: String? = null

    try {
        println("College Name: ${college!!}")
    } catch (e: NullPointerException) {
        println("Exception Caught: Null value found!")
    }

    println("Program Completed Successfully")
}
