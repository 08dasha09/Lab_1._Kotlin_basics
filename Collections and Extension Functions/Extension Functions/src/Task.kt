fun String.removeSpaces(): String {
    return this.replace(" ", "")
}

fun testExtension() {
    val text = "Hello Kotlin World"
    val result = text.removeSpaces()
    println(result)
}