package com.siakad.service;

import com.siakad.exception.*;
import com.siakad.model.Course;
import com.siakad.model.Enrollment;
import com.siakad.model.Student;
import com.siakad.repository.CourseRepository;
import com.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit test untuk class EnrollmentService
 * Menggunakan JUnit 5 dan Mockito sesuai Petunjuk Pengerjaan UTS.
 */
class EnrollmentServiceTest {

    private StudentRepository studentRepository;
    private CourseRepository courseRepository;
    private NotificationService notificationService;
    private GradeCalculator gradeCalculator;
    private EnrollmentService enrollmentService;

    @BeforeEach
    void setUp() {
        studentRepository = mock(StudentRepository.class);
        courseRepository = mock(CourseRepository.class);
        notificationService = mock(NotificationService.class);
        gradeCalculator = mock(GradeCalculator.class);

        enrollmentService = new EnrollmentService(
                studentRepository,
                courseRepository,
                notificationService,
                gradeCalculator
        );
    }

    // === Positive Scenario: Successful Enrollment ===
    @Test
    void testEnrollCourseSuccess() {
        Student student = new Student("STU001", "Andi", "andi@campus.ac.id", "Informatika", 3, 3.2, "ACTIVE");
        Course course = new Course("CS101", "Pemrograman", 3, 40, 20, "Dr. Budi");

        when(studentRepository.findById("STU001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("STU001", "CS101")).thenReturn(true);

        Enrollment result = enrollmentService.enrollCourse("STU001", "CS101");

        assertNotNull(result);
        assertEquals("STU001", result.getStudentId());
        assertEquals("CS101", result.getCourseCode());
        assertEquals("APPROVED", result.getStatus());
        assertNotNull(result.getEnrollmentId());
        assertNotNull(result.getEnrollmentDate());

        verify(courseRepository).update(course);
        verify(notificationService).sendEmail(eq("andi@campus.ac.id"), anyString(), contains("Pemrograman"));
    }

    // === Exception Scenarios ===

    @Test
    void testEnrollCourse_StudentNotFound() {
        when(studentRepository.findById("STU999")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.enrollCourse("STU999", "CS101"));
    }

    @Test
    void testEnrollCourse_StudentSuspended() {
        Student suspended = new Student("STU002", "Budi", "budi@campus.ac.id", "TI", 3, 2.0, "SUSPENDED");
        when(studentRepository.findById("STU002")).thenReturn(suspended);

        assertThrows(EnrollmentException.class, () ->
                enrollmentService.enrollCourse("STU002", "CS101"));
    }

    @Test
    void testEnrollCourse_CourseNotFound() {
        Student student = new Student("STU001", "Andi", "andi@campus.ac.id", "TI", 3, 3.0, "ACTIVE");
        when(studentRepository.findById("STU001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS404")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.enrollCourse("STU001", "CS404"));
    }

    @Test
    void testEnrollCourse_CourseFull() {
        Student student = new Student("STU001", "Andi", "andi@campus.ac.id", "TI", 3, 3.0, "ACTIVE");
        Course course = new Course("CS101", "Pemrograman", 3, 30, 30, "Dr. Budi");

        when(studentRepository.findById("STU001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);

        assertThrows(CourseFullException.class, () ->
                enrollmentService.enrollCourse("STU001", "CS101"));
    }

    @Test
    void testEnrollCourse_PrerequisiteNotMet() {
        Student student = new Student("STU001", "Andi", "andi@campus.ac.id", "TI", 3, 3.0, "ACTIVE");
        Course course = new Course("CS101", "Pemrograman", 3, 30, 20, "Dr. Budi");

        when(studentRepository.findById("STU001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("STU001", "CS101")).thenReturn(false);

        assertThrows(PrerequisiteNotMetException.class, () ->
                enrollmentService.enrollCourse("STU001", "CS101"));
    }

    // === validateCreditLimit (STUB Scenario) ===

    @Test
    void testValidateCreditLimit_Valid() {
        Student student = new Student("STU001", "Andi", "andi@campus.ac.id", "TI", 3, 3.5, "ACTIVE");
        when(studentRepository.findById("STU001")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(3.5)).thenReturn(24);

        boolean result = enrollmentService.validateCreditLimit("STU001", 21);
        assertTrue(result);
    }

    @Test
    void testValidateCreditLimit_ExceedsLimit() {
        Student student = new Student("STU001", "Andi", "andi@campus.ac.id", "TI", 3, 2.0, "ACTIVE");
        when(studentRepository.findById("STU001")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(2.0)).thenReturn(18);

        boolean result = enrollmentService.validateCreditLimit("STU001", 20);
        assertFalse(result);
    }

    @Test
    void testValidateCreditLimit_StudentNotFound() {
        when(studentRepository.findById("UNKNOWN")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.validateCreditLimit("UNKNOWN", 10));
    }

    // === dropCourse (STUB Scenario) ===

    @Test
    void testDropCourse_Success() {
        Student student = new Student("STU001", "Andi", "andi@campus.ac.id", "TI", 3, 3.2, "ACTIVE");
        Course course = new Course("CS101", "Pemrograman", 3, 40, 25, "Dr. Budi");

        when(studentRepository.findById("STU001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);

        enrollmentService.dropCourse("STU001", "CS101");

        assertEquals(24, course.getEnrolledCount());
        verify(courseRepository).update(course);
        verify(notificationService).sendEmail(eq("andi@campus.ac.id"), anyString(), contains("Pemrograman"));
    }

    @Test
    void testDropCourse_StudentNotFound() {
        when(studentRepository.findById("X")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.dropCourse("X", "CS101"));
    }

    @Test
    void testDropCourse_CourseNotFound() {
        Student student = new Student("STU001", "Andi", "andi@campus.ac.id", "TI", 3, 3.2, "ACTIVE");
        when(studentRepository.findById("STU001")).thenReturn(student);
        when(courseRepository.findByCourseCode("NONE")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.dropCourse("STU001", "NONE"));
    }
}
