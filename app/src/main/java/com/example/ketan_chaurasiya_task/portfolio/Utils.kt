package com.example.ketan_chaurasiya_task.portfolio

object Utils {


    fun Double.format(digits: Int) = "%,.${digits}f".format(this)
}