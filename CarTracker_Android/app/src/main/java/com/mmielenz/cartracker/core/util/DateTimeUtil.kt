package com.mmielenz.cartracker.core.util

import java.time.Instant
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

fun Long?.toOffsetDateTime(): OffsetDateTime =
    Instant.ofEpochMilli(this ?: System.currentTimeMillis())
        .atOffset(ZoneOffset.systemDefault().rules.getOffset(Instant.now()))

fun OffsetDateTime.formatIso(): String =
    this.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)

fun OffsetDateTime.formatGerman(): String =
    this.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
