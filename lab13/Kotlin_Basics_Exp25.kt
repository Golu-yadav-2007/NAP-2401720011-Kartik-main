
fun main() {

    // 1. Hello World
    println("Hello Kotlin!!!")

    // 2. Employee Bonus
    print("Enter Department (IT/HR/Other): ")
    val dept = readln().uppercase()

    print("Enter Years of Experience: ")
    val years = readln().toInt()

    print("Enter Salary: ")
    val salary = readln().toDouble()

    val bonus = when {
        dept == "IT" && years > 5 -> salary * 0.20
        dept == "HR" && years > 3 -> salary * 0.15
        else -> salary * 0.10
    }

    println("Bonus Amount: $bonus")

    // 3. Average of Individual Digits
    print("Enter an Integer: ")
    val number = kotlin.math.abs(readln().toLong())

    var num = number
    var sum = 0
    var count = 0

    if (num == 0L) {
        count = 1
    } else {
        while (num > 0) {
            sum += (num % 10).toInt()
            count++
            num /= 10
        }
    }

    val average = sum.toDouble() / count

    println("Average of Digits: $average")
}
