package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class CourseGrade
 * Menggunakan JUnit 5 sesuai Petunjuk Pengerjaan UTS.
 */
class CourseGradeTest {

    private CourseGrade courseGrade;

    @BeforeEach
    void setUp() {
        courseGrade = new CourseGrade("CS101", 3, 4.0);
    }

    @Test
    void testDefaultConstructor() {
        CourseGrade defaultGrade = new CourseGrade();
        assertNull(defaultGrade.getCourseCode());
        assertEquals(0, defaultGrade.getCredits());
        assertEquals(0.0, defaultGrade.getGradePoint());
    }

    @Test
    void testParameterizedConstructor() {
        assertEquals("CS101", courseGrade.getCourseCode());
        assertEquals(3, courseGrade.getCredits());
        assertEquals(4.0, courseGrade.getGradePoint());
    }

    @Test
    void testSettersAndGetters() {
        courseGrade.setCourseCode("CS202");
        courseGrade.setCredits(4);
        courseGrade.setGradePoint(3.5);

        assertEquals("CS202", courseGrade.getCourseCode());
        assertEquals(4, courseGrade.getCredits());
        assertEquals(3.5, courseGrade.getGradePoint());
    }

    @Test
    void testGradePointBoundaryValues() {
        courseGrade.setGradePoint(0.0);
        assertEquals(0.0, courseGrade.getGradePoint());

        courseGrade.setGradePoint(4.0);
        assertEquals(4.0, courseGrade.getGradePoint());
    }
}
