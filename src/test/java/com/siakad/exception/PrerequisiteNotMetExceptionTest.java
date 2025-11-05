package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk PrerequisiteNotMetException
 * Menggunakan JUnit 5 sesuai dengan Petunjuk Pengerjaan UTS.
 */
class PrerequisiteNotMetExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String message = "Prasyarat mata kuliah tidak terpenuhi";
        PrerequisiteNotMetException exception = new PrerequisiteNotMetException(message);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        String message = "Prasyarat mata kuliah tidak terpenuhi";
        Throwable cause = new IllegalArgumentException("Belum lulus mata kuliah pendahuluan");

        PrerequisiteNotMetException exception = new PrerequisiteNotMetException(message, cause);

        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void testThrowPrerequisiteNotMetException() {
        Exception exception = assertThrows(PrerequisiteNotMetException.class, () -> {
            throw new PrerequisiteNotMetException("Mahasiswa belum memenuhi prasyarat KRS");
        });
        assertEquals("Mahasiswa belum memenuhi prasyarat KRS", exception.getMessage());
    }
}
