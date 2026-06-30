package com.example.roomsplit.data.local

import androidx.room.TypeConverter
import com.example.roomsplit.domain.model.SplitType

class Converters {
    @TypeConverter
    fun fromSplitType(value: SplitType): String {
        return value.name
    }

    @TypeConverter
    fun toSplitType(value: String): SplitType {
        return SplitType.valueOf(value)
    }
}
