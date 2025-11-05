package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk StudentNotFoundException
 * Menggunakan JUnit 5 sesuai Petunjuk Pengerjaan UTS.
 */
class StudentNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String message = "Mahasiswa tidak ditemukan";
        StudentNotFoundException exception = new StudentNotFoundException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        String message = "Mahasiswa tidak ditemukan";
        Throwable cause = new NullPointerException("Data mahasiswa null");

        StudentNotFoundException exception = new StudentNotFoundException(message, cause);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void testThrowStudentNotFoundException() {
        Exception exception = assertThrows(StudentNotFoundException.class, () -> {
            throw new StudentNotFoundException("NIM tidak terdaftar di sistem");
        });
        assertEquals("NIM tidak terdaftar di sistem", exception.getMessage());
    }
}
