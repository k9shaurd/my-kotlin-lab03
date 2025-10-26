open class Rows(private val value: String) {
    val length: Int
        get() = value.length

    open fun insertLetter(): String {
        return value.toList().joinToString(separator = " ")
    }

    fun getValue(): String = value
}

class UpperCaseLetter(value: String) : Rows(value.uppercase()) {
    override fun insertLetter(): String {
        return getValue().toList().joinToString(separator = "/")
    }
}
class LowerCaseLetter(value: String) : Rows(value.lowercase()) {
    override fun insertLetter(): String {
        return getValue().toList().joinToString(separator = "\\")
    }
}

fun main() {
    println("type text for uppercase")
    var text = readlnOrNull().toString()
    val up = UpperCaseLetter(text)

    println("type text for lower case")
    text = readlnOrNull().toString()
    val down = LowerCaseLetter(text)

    println(up.insertLetter())
    println(down.insertLetter())
    println(down.length)
}