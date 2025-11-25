package com.github.skiff2011.labnews.utils

import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset

fun LocalDateTime.utc(): LocalDateTime = this.atZone(ZoneId.systemDefault())
    .withZoneSameInstant(ZoneOffset.UTC)
    .toLocalDateTime()

fun LocalDateTime.local(): LocalDateTime = this.atZone(ZoneOffset.UTC)
    .withZoneSameInstant(ZoneId.systemDefault())
    .toLocalDateTime()