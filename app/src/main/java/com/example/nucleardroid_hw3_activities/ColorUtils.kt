package com.example.nucleardroid_hw3_activities


import kotlin.math.roundToInt
import kotlin.random.Random

data class Color(val red: Float, val green: Float, val blue: Float)

fun randomColor(random: Random = Random.Default): Color {
    val r = random.nextInt(256)
    val g = random.nextInt(256)
    val b = random.nextInt(256)
    return Color(r / 255f, g / 255f, b / 255f)
}

fun Color.toHex(): String {
    fun ch(c: Float): String =
        (c * 255).roundToInt()
            .coerceIn(0, 255)
            .toString(16)
            .uppercase()
            .padStart(2, '0')
    return "#${ch(this.red)}${ch(this.green)}${ch(this.blue)}"
}