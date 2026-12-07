package com.example.kotlinfundamentals

object GradeCalculator {
    fun calculateGrade(avgMark: Double): Char {
        return when {
            avgMark >= 80   ->  'A'
            avgMark >= 70   ->  'B'
            avgMark >= 60   ->  'C'
            else    ->  'F'
        }
    }
}