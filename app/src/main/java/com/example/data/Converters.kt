package com.example.data

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromIntList(list: List<Int>): String {
        return list.joinToString(",")
    }

    @TypeConverter
    fun toIntList(data: String): List<Int> {
        if (data.isEmpty()) return emptyList()
        return data.split(",").map { it.toInt() }
    }

    @TypeConverter
    fun fromStringList(list: List<String>): String {
        return list.joinToString(",")
    }

    @TypeConverter
    fun toStringList(data: String): List<String> {
        if (data.isEmpty()) return emptyList()
        return data.split(",")
    }

    @TypeConverter
    fun fromBooleanList(list: List<Boolean>): String {
        return list.joinToString(",") { it.toString() }
    }

    @TypeConverter
    fun toBooleanList(data: String): List<Boolean> {
        if (data.trim().isEmpty()) return emptyList()
        return data.split(",").map { it.toBoolean() }
    }
}
