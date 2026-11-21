
class Student(
    private val rollNo: Int,
    private var name: String,
    private var course: String,
    private var percentage: Double
) {

    // Function to update student details
    fun updateData() {
        print("Enter Name: ")
        name = readln()

        print("Enter Course: ")
        course = readln()

        print("Enter Percentage: ")
        percentage = readln().toDouble()
    }

    // Function to display details
    fun display() {
        println("\nStudent Details")
        println("Roll No: $rollNo")
        println("Name: $name")
        println("Course: $course")
        println("Percentage: $percentage%")
    }
}

fun main() {

    val s1 = Student(101, "Kartik", "BCA", 85.5)
    val s2 = Student(102, "Rahul", "BBA", 90.0)

    println("Enter Student 1 Details:")
    s1.updateData()
    s1.display()

    println("\nEnter Student 2 Details:")
    s2.updateData()
    s2.display()
}
