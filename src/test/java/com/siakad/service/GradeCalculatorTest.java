package com.siakad.service;

import com.siakad.model.CourseGrade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class GradeCalculator
 * Menggunakan JUnit 5 sesuai Petunjuk Pengerjaan UTS.
 */
class GradeCalculatorTest {

    private GradeCalculator gradeCalculator;
    private List<CourseGrade> grades;

    @BeforeEach
    void setUp() {
        gradeCalculator = new GradeCalculator();
        grades = new ArrayList<>();
    }

    // === calculateGPA ===

    @Test
    void testCalculateGPA_NormalCase() {
        grades.add(new CourseGrade("CS101", 3, 4.0)); // 12
        grades.add(new CourseGrade("CS102", 2, 3.0)); // 6
        double gpa = gradeCalculator.calculateGPA(grades);
        assertEquals(3.6, gpa);
    }

    @Test
    void testCalculateGPA_EmptyList() {
        double gpa = gradeCalculator.calculateGPA(new ArrayList<>());
        assertEquals(0.0, gpa);
    }

    @Test
    void testCalculateGPA_NullList() {
        double gpa = gradeCalculator.calculateGPA(null);
        assertEquals(0.0, gpa);
    }

    @Test
    void testCalculateGPA_InvalidGradePointTooHigh() {
        grades.add(new CourseGrade("CS101", 3, 4.5));
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_InvalidGradePointNegative() {
        grades.add(new CourseGrade("CS101", 3, -1.0));
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_ZeroCredits() {
        grades.add(new CourseGrade("CS101", 0, 4.0));
        double gpa = gradeCalculator.calculateGPA(grades);
        assertEquals(0.0, gpa);
    }

    // === determineAcademicStatus ===

    @Test
    void testDetermineAcademicStatus_Semester1To2() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.5, 1));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(1.5, 2));
    }

    @Test
    void testDetermineAcademicStatus_Semester3To4() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.5, 3));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.1, 4));
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.8, 4));
    }

    @Test
    void testDetermineAcademicStatus_Semester5Plus() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(3.0, 5));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.3, 6));
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.5, 8));
    }

    @Test
    void testDetermineAcademicStatus_InvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.determineAcademicStatus(-1, 3));
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.determineAcademicStatus(4.5, 3));
    }

    @Test
    void testDetermineAcademicStatus_InvalidSemester() {
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.determineAcademicStatus(3.0, 0));
    }

    // === calculateMaxCredits ===

    @Test
    void testCalculateMaxCredits_AllRanges() {
        assertEquals(24, gradeCalculator.calculateMaxCredits(3.2));
        assertEquals(21, gradeCalculator.calculateMaxCredits(2.7));
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.2));
        assertEquals(15, gradeCalculator.calculateMaxCredits(1.8));
    }

    @Test
    void testCalculateMaxCredits_InvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateMaxCredits(-1));
        assertThrows(IllegalArgumentException.class, () -> gradeCalculator.calculateMaxCredits(4.5));
    }
}
