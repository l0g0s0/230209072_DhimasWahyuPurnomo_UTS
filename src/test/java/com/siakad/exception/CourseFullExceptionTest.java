package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk CourseFullException
 * Menggunakan JUnit 5 sesuai petunjuk pengerjaan UTS.
 */
class CourseFullExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String message = "Kelas sudah penuh";
        CourseFullException exception = new CourseFullException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        String message = "Kelas sudah penuh";
        Throwable cause = new IllegalStateException("Jumlah mahasiswa melebihi kapasitas");

        CourseFullException exception = new CourseFullException(message, cause);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void testThrowCourseFullException() {
        Exception exception = assertThrows(CourseFullException.class, () -> {
            throw new CourseFullException("Tidak dapat menambah mahasiswa baru");
        });
        assertEquals("Tidak dapat menambah mahasiswa baru", exception.getMessage());
    }
}
