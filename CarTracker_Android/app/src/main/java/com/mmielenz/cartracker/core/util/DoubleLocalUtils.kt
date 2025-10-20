package com.mmielenz.cartracker.core.util

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.ParseException
import java.util.Locale

fun String.toDoubleLocale(locale: Locale = Locale.getDefault()): Double? {
    if (this.isBlank()) return null

    val decimalSeparator = DecimalFormatSymbols.getInstance(locale).decimalSeparator
    val otherSeparator = if (decimalSeparator == ',') '.' else ','

    val normalizedInput = this
        .replace("\\s".toRegex(), "") // Leerzeichen entfernen
        .replace(otherSeparator, decimalSeparator)

    val df = DecimalFormat.getInstance(locale) as DecimalFormat
    df.isParseBigDecimal = true

    return try {
        val parsed = df.parse(normalizedInput)
        parsed?.toDouble()
    } catch (e: ParseException) {
        null
    }
}


fun String?.toStringLocale(
    locale: Locale = Locale.getDefault(), maxFractionDigits: Int = 2
): String {
    if (this == null) return ""
    val decimalSeparator = DecimalFormatSymbols.getInstance(locale).decimalSeparator
    val otherSeparator = if (decimalSeparator == ',') '.' else ','

    return this.replace("\\s".toRegex(), "") // Leerzeichen entfernen
        .replace(otherSeparator, decimalSeparator)
}

fun Double?.toStringLocale(
    locale: Locale = Locale.getDefault(), maxFractionDigits: Int = 2
): String {
    if (this == null) return ""
    return this.toString().toStringLocale(locale, maxFractionDigits)
}