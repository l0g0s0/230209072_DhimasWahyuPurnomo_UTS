package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class Course
 * Menggunakan JUnit 5 sesuai Petunjuk Pengerjaan UTS.
 */
class CourseTest {

    private Course course;

    @BeforeEach
    void setUp() {
        course = new Course("CS101", "Pemrograman Dasar", 3, 40, 25, "Dr. Andi");
    }

    @Test
    void testDefaultConstructor() {
        Course defaultCourse = new Course();
        assertNotNull(defaultCourse.getPrerequisites());
        assertTrue(defaultCourse.getPrerequisites().isEmpty());
    }

    @Test
    void testParameterizedConstructor() {
        assertEquals("CS101", course.getCourseCode());
        assertEquals("Pemrograman Dasar", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(40, course.getCapacity());
        assertEquals(25, course.getEnrolledCount());
        assertEquals("Dr. Andi", course.getLecturer());
        assertNotNull(course.getPrerequisites());
        assertTrue(course.getPrerequisites().isEmpty());
    }

    @Test
    void testSettersAndGetters() {
        course.setCourseCode("CS202");
        course.setCourseName("Struktur Data");
        course.setCredits(4);
        course.setCapacity(50);
        course.setEnrolledCount(30);
        course.setLecturer("Dr. Budi");

        assertEquals("CS202", course.getCourseCode());
        assertEquals("Struktur Data", course.getCourseName());
        assertEquals(4, course.getCredits());
        assertEquals(50, course.getCapacity());
        assertEquals(30, course.getEnrolledCount());
        assertEquals("Dr. Budi", course.getLecturer());
    }

    @Test
    void testAddPrerequisite() {
        course.addPrerequisite("CS100");
        assertEquals(1, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("CS100"));
    }

    @Test
    void testAddPrerequisiteWhenNullList() {
        Course c = new Course();
        c.setPrerequisites(null); // Simulasikan null
        c.addPrerequisite("CS001");
        assertNotNull(c.getPrerequisites());
        assertTrue(c.getPrerequisites().contains("CS001"));
    }

    @Test
    void testSetPrerequisites() {
        List<String> prereqs = new ArrayList<>();
        prereqs.add("CS050");
        prereqs.add("CS060");

        course.setPrerequisites(prereqs);
        assertEquals(2, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("CS050"));
        assertTrue(course.getPrerequisites().contains("CS060"));
    }
}
