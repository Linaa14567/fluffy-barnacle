package E_learning.service;

import E_learning.dao.impl.EnrollmentDAOImpl;
import E_learning.model.Enrollment;

import java.util.List;

public class EnrollmentService {
    private final EnrollmentDAOImpl enrollmentDAO = new EnrollmentDAOImpl();

    public Enrollment enrollStudent(Enrollment enrollment) {
        // Validation
        if (enrollment.getCourseId() == null || enrollment.getCourseId() <= 0) {
            System.err.println("Invalid course ID");
            return null;
        }

        if (enrollment.getStudentName() == null || enrollment.getStudentName().trim().isEmpty()) {
            System.err.println("Student name is required");
            return null;
        }

        if (enrollment.getEmail() == null || enrollment.getEmail().trim().isEmpty()) {
            System.err.println("Email is required");
            return null;
        }

        if (!isValidEmail(enrollment.getEmail())) {
            System.err.println("Invalid email format");
            return null;
        }


        return enrollmentDAO.create(enrollment);
    }

    /**
     * Process payment for enrollment
     */
    public boolean processPayment(Integer enrollmentId) {
        if (enrollmentId == null || enrollmentId <= 0) {
            System.err.println("Invalid enrollment ID");
            return false;
        }

        Enrollment enrollment = enrollmentDAO.getById(enrollmentId);
        if (enrollment == null) {
            System.err.println("Enrollment not found");
            return false;
        }

        if ("PAID".equals(enrollment.getPaymentStatus())) {
            System.err.println("This enrollment has already been paid");
            return false;
        }

        if ("CANCELLED".equals(enrollment.getPaymentStatus())) {
            System.err.println("Cannot process payment for cancelled enrollment");
            return false;
        }

        return enrollmentDAO.updatePaymentStatus(enrollmentId, "PAID");
    }

    /**
     * Cancel enrollment payment
     */
    public boolean cancelPayment(Integer enrollmentId) {
        if (enrollmentId == null || enrollmentId <= 0) {
            System.err.println("Invalid enrollment ID");
            return false;
        }

        Enrollment enrollment = enrollmentDAO.getById(enrollmentId);
        if (enrollment == null) {
            System.err.println("Enrollment not found");
            return false;
        }

        return enrollmentDAO.updatePaymentStatus(enrollmentId, "CANCELLED");
    }

    /**
     * Get enrollment by ID
     */
    public Enrollment getEnrollmentById(Integer id) {
        if (id == null || id <= 0) {
            System.err.println("Invalid enrollment ID");
            return null;
        }
        return enrollmentDAO.getById(id);
    }

    /**
     * Search enrollments by course ID
     */
    public List<Enrollment> searchByCourseId(Integer courseId) {
        if (courseId == null || courseId <= 0) {
            System.err.println("Invalid course ID");
            return List.of();
        }
        return enrollmentDAO.searchByCourseId(courseId);
    }

    /**
     * Search enrollments by student name
     */
    public List<Enrollment> searchByStudentName(String studentName) {
        if (studentName == null || studentName.trim().isEmpty()) {
            System.err.println("Student name is required");
            return List.of();
        }
        return enrollmentDAO.searchByStudentName(studentName);
    }

    /**
     * Search enrollments by payment status
     */
    public List<Enrollment> searchByPaymentStatus(String paymentStatus) {
        if (paymentStatus == null || paymentStatus.trim().isEmpty()) {
            System.err.println("Payment status is required");
            return List.of();
        }

        // Validate payment status
        if (!paymentStatus.equals("PENDING") &&
                !paymentStatus.equals("PAID") &&
                !paymentStatus.equals("CANCELLED")) {
            System.err.println("Invalid payment status. Must be PENDING, PAID, or CANCELLED");
            return List.of();
        }

        return enrollmentDAO.searchByPaymentStatus(paymentStatus);
    }

    /**
     * Get all enrollments
     */
    public List<Enrollment> getAllEnrollments() {
        return enrollmentDAO.getAll();
    }

    /**
     * Validate email format
     */
    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }
}
