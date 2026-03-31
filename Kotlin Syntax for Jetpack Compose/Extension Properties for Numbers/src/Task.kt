val Int.dp: String
    get() = "${this}dp"

fun testExtensionProperty(): String {
    val size = 16
    return size.dp
}