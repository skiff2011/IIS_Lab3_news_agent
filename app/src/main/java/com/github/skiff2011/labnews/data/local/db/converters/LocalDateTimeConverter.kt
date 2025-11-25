package com.github.skiff2011.labnews.data.local.db.converters

import androidx.room.TypeConverter
import java.time.LocalDateTime


class LocalDateTimeConverter {

    @TypeConverter
    fun fromLocalDateTime(value: LocalDateTime?): String? =
        value?.toString()

    @TypeConverter
    fun toLocalDateTime(value: String?): LocalDateTime? =
        value?.let { LocalDateTime.parse(it) }
}