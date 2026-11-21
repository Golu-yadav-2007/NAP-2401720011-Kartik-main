
fun main() {

    // 1. Default Parameters
    fun student(name: String = "Kartik", age: Int = 20) {
        println("Name: $name, Age: $age")
    }

    student()
    student("Rahul", 21)

    // 2. Named Arguments (Out of Order)
    student(age = 22, name = "Aman")

    // 3. Vararg Function
    fun numbers(vararg nums: Int) {
        for (n in nums) {
            println(n)
        }
    }

    numbers(10, 20, 30, 40, 50)

    // 4. Higher Order Function
    fun calculate(list: List<Int>, operation: (Int) -> Int) {
        for (n in list) {
            println(operation(n))
        }
    }

    calculate(listOf(1, 2, 3, 4, 5)) { it * it }
}
