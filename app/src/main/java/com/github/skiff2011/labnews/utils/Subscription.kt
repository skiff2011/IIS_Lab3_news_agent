package com.github.skiff2011.labnews.utils

import com.github.skiff2011.labnews.model.SyncInterval

fun SyncInterval.getText(): String {
    return when (this) {
        SyncInterval.MINUTES_15 -> "15 minutes"
        SyncInterval.MINUTES_30 -> "30 minutes"
        SyncInterval.MINUTES_45 -> "45 minutes"
        SyncInterval.HOUR_1 -> "1 hour"
        SyncInterval.HOURS_2 -> "2 hours"
        SyncInterval.HOURS_4 -> "4 hours"
        SyncInterval.HOURS_8 -> "8 hours"
    }
}