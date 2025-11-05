package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk EnrollmentException
 * Menggunakan JUnit 5 sesuai dengan Petunjuk Pengerjaan UTS.
 */
class EnrollmentExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String message = "Terjadi kesalahan dalam proses enrollment";
        EnrollmentException exception = new EnrollmentException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        String message = "Terjadi kesalahan dalam proses enrollment";
        Throwable cause = new RuntimeException("Koneksi database gagal");

        EnrollmentException exception = new EnrollmentException(message, cause);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void testThrowEnrollmentException() {
        Exception exception = assertThrows(EnrollmentException.class, () -> {
            throw new EnrollmentException("Gagal menambahkan mahasiswa ke kelas");
        });
        assertEquals("Gagal menambahkan mahasiswa ke kelas", exception.getMessage());
    }
}
