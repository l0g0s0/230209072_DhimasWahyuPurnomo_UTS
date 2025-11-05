package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk CourseNotFoundException
 * Menggunakan JUnit 5 sesuai petunjuk pengerjaan.
 */
class CourseNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String message = "Mata kuliah tidak ditemukan";
        CourseNotFoundException exception = new CourseNotFoundException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        String message = "Mata kuliah tidak ditemukan";
        Throwable cause = new NullPointerException("Data mata kuliah null");

        CourseNotFoundException exception = new CourseNotFoundException(message, cause);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void testThrowCourseNotFoundException() {
        Exception exception = assertThrows(CourseNotFoundException.class, () -> {
            throw new CourseNotFoundException("Kode MK tidak valid");
        });
        assertEquals("Kode MK tidak valid", exception.getMessage());
    }
}
