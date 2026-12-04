fun String.isPalindrome() = equals(reversed(), true)
fun Int.square() = this * this

fun greetUser(name: String?) = "Hello, ${name ?: "Guest"}!"
fun shout(text: String?) = text?.uppercase() ?: "NO TEXT"

fun main() {
    println("Madam".isPalindrome())
    println("Kotlin".isPalindrome())
    println(5.square())
    println(greetUser("Asha"))
    println(greetUser(null))
    println(shout("hi"))
    println(shout(null))
}
