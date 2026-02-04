package E_learning.dao;

import E_learning.model.Enrollment;

import java.util.List;

public interface EnrollmentDAO {
    /**
     * Create a new enrollment
     */
    Enrollment create(Enrollment enrollment);

    /**
     * Get enrollment by ID
     */
    Enrollment getById(Integer id);

    /**
     * Update enrollment payment status
     */
    boolean updatePaymentStatus(Integer enrollmentId, String paymentStatus);

    /**
     * Search enrollments by course ID
     */
    List<Enrollment> searchByCourseId(Integer courseId);

    /**
     * Search enrollments by student name
     */
    List<Enrollment> searchByStudentName(String studentName);

    /**
     * Search enrollments by payment status
     */
    List<Enrollment> searchByPaymentStatus(String paymentStatus);

    /**
     * Get all enrollments
     */
    List<Enrollment> getAll();
}

