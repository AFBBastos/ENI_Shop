package com.eniecole.eni_shop.utils

import androidx.room.TypeConverter
import java.util.Date

class DateConverter {

    @TypeConverter
    fun dateToTimestamp(date : Date) : Long {
        return date.time
    }

    @TypeConverter
    fun timestampToDate(time : Long): Date{
        return Date(time)
    }

}