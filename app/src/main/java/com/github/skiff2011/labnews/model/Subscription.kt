package com.github.skiff2011.labnews.model

import java.time.LocalDateTime

data class Subscription(
    val query: String,
    val interval: SyncInterval,
    val syncTime: LocalDateTime,
)

enum class SyncInterval(val minutes: Int) {
    MINUTES_15(15),
    MINUTES_30(30),
    MINUTES_45(45),
    HOUR_1(60),
    HOURS_2(120),
    HOURS_4(240),
    HOURS_8(480);

    companion object {
        fun fromMinutes(minutes: Int): SyncInterval {
            return entries.first { it.minutes == minutes }
        }
    }
}