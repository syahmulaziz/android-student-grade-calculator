package com.example.kotlinfundamentals

import org.junit.Assert.assertEquals
import org.junit.Test

class GradeCalculatorTest {
    @Test
    fun gradeA_whenAverageIs85() {
        val result = GradeCalculator.calculateGrade(85.0)

        assertEquals('A', result)
    }

    @Test
    fun gradeB_whenAverageIs75() {
        val result = GradeCalculator.calculateGrade(75.0)

        assertEquals('B', result)
    }

    @Test
    fun gradeC_whenAverageIs65() {
        val result = GradeCalculator.calculateGrade(65.0)

        assertEquals('C', result)
    }

    @Test
    fun gradeF_whenAverageIs45() {
        val result = GradeCalculator.calculateGrade(45.0)

        assertEquals('F', result)
    }

    //Boundary test
    @Test
    fun gradeF_whenAverageIs59_99() {
        val result = GradeCalculator.calculateGrade(59.99)

        assertEquals('F', result)
    }

    @Test
    fun gradeC_whenAverageIs60() {
        val result = GradeCalculator.calculateGrade(60.0)

        assertEquals('C', result)
    }

    @Test
    fun gradeC_whenAverageIs69_99() {
        val result = GradeCalculator.calculateGrade(69.99)

        assertEquals('C', result)
    }

    @Test
    fun gradeB_whenAverageIs70() {
        val result = GradeCalculator.calculateGrade(70.0)

        assertEquals('B', result)
    }

    @Test
    fun gradeB_whenAverageIs79_99() {
        val result = GradeCalculator.calculateGrade(79.99)

        assertEquals('B', result)
    }

    @Test
    fun gradeA_whenAverageIs80() {
        val result = GradeCalculator.calculateGrade(80.0)

        assertEquals('A', result)
    }
}