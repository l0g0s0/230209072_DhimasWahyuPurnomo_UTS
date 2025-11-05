package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class Student
 * Menggunakan JUnit 5 sesuai Petunjuk Pengerjaan UTS.
 */
class StudentTest {

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student("STU001", "Andi Pratama", "andi@poltek.ac.id",
                "Teknik Informatika", 3, 3.25, "ACTIVE");
    }

    @Test
    void testDefaultConstructor() {
        Student s = new Student();
        assertNull(s.getStudentId());
        assertNull(s.getName());
        assertNull(s.getEmail());
        assertNull(s.getMajor());
        assertEquals(0, s.getSemester());
        assertEquals(0.0, s.getGpa());
        assertNull(s.getAcademicStatus());
    }

    @Test
    void testParameterizedConstructor() {
        assertEquals("STU001", student.getStudentId());
        assertEquals("Andi Pratama", student.getName());
        assertEquals("andi@poltek.ac.id", student.getEmail());
        assertEquals("Teknik Informatika", student.getMajor());
        assertEquals(3, student.getSemester());
        assertEquals(3.25, student.getGpa());
        assertEquals("ACTIVE", student.getAcademicStatus());
    }

    @Test
    void testSettersAndGetters() {
        student.setStudentId("STU002");
        student.setName("Budi Santoso");
        student.setEmail("budi@poltek.ac.id");
        student.setMajor("Rekayasa Keamanan Siber");
        student.setSemester(5);
        student.setGpa(2.75);
        student.setAcademicStatus("PROBATION");

        assertEquals("STU002", student.getStudentId());
        assertEquals("Budi Santoso", student.getName());
        assertEquals("budi@poltek.ac.id", student.getEmail());
        assertEquals("Rekayasa Keamanan Siber", student.getMajor());
        assertEquals(5, student.getSemester());
        assertEquals(2.75, student.getGpa());
        assertEquals("PROBATION", student.getAcademicStatus());
    }

    @Test
    void testChangeAcademicStatusToSuspended() {
        student.setAcademicStatus("SUSPENDED");
        assertEquals("SUSPENDED", student.getAcademicStatus());
    }

    @Test
    void testUpdateGpaValue() {
        student.setGpa(3.9);
        assertTrue(student.getGpa() > 3.0);
        assertEquals(3.9, student.getGpa());
    }
}
