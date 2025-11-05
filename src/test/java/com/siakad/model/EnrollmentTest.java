package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class Enrollment
 * Menggunakan JUnit 5 sesuai Petunjuk Pengerjaan UTS.
 */
class EnrollmentTest {

    private Enrollment enrollment;
    private LocalDateTime now;

    @BeforeEach
    void setUp() {
        now = LocalDateTime.now();
        enrollment = new Enrollment("ENR001", "STU001", "CS101", now, "PENDING");
    }

    @Test
    void testDefaultConstructor() {
        Enrollment e = new Enrollment();
        assertNull(e.getEnrollmentId());
        assertNull(e.getStudentId());
        assertNull(e.getCourseCode());
        assertNull(e.getEnrollmentDate());
        assertNull(e.getStatus());
    }

    @Test
    void testParameterizedConstructor() {
        assertEquals("ENR001", enrollment.getEnrollmentId());
        assertEquals("STU001", enrollment.getStudentId());
        assertEquals("CS101", enrollment.getCourseCode());
        assertEquals(now, enrollment.getEnrollmentDate());
        assertEquals("PENDING", enrollment.getStatus());
    }

    @Test
    void testSettersAndGetters() {
        LocalDateTime date = LocalDateTime.of(2025, 1, 10, 10, 30);
        enrollment.setEnrollmentId("ENR002");
        enrollment.setStudentId("STU002");
        enrollment.setCourseCode("CS202");
        enrollment.setEnrollmentDate(date);
        enrollment.setStatus("APPROVED");

        assertEquals("ENR002", enrollment.getEnrollmentId());
        assertEquals("STU002", enrollment.getStudentId());
        assertEquals("CS202", enrollment.getCourseCode());
        assertEquals(date, enrollment.getEnrollmentDate());
        assertEquals("APPROVED", enrollment.getStatus());
    }

    @Test
    void testChangeStatusToRejected() {
        enrollment.setStatus("REJECTED");
        assertEquals("REJECTED", enrollment.getStatus());
    }

    @Test
    void testEnrollmentDateNotNullAfterSet() {
        LocalDateTime newDate = LocalDateTime.of(2025, 5, 1, 12, 0);
        enrollment.setEnrollmentDate(newDate);
        assertNotNull(enrollment.getEnrollmentDate());
        assertEquals(newDate, enrollment.getEnrollmentDate());
    }
}
