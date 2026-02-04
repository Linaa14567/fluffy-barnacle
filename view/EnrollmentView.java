//package E_learning.view;
//
//import E_learning.model.Course;
//import E_learning.model.Enrollment;
//import E_learning.service.CourseService;
//import E_learning.service.EnrollmentService;
//import E_learning.util.InputUtil;
//
//import java.util.List;
//
//public class EnrollmentView {
//    private final EnrollmentService enrollmentService;
//    private final CourseService courseService;
//
//    public EnrollmentView() {
//        this.enrollmentService = new EnrollmentService();
//        this.courseService = new CourseService();
//    }
//
//    /**
//     * Display enrollment management menu
//     */
//    public void displayMenu() {
//        while (true) {
//            InputUtil.displayHeader("ENROLLMENT MANAGEMENT");
//            System.out.println("1. List All");
//            System.out.println("2. Search");
//            System.out.println("3. Add New (Enroll Student)");
//            System.out.println("4. Update (Process Payment)");
//            System.out.println("5. Delete (Cancel Enrollment)");
//            System.out.println("6. Exit (Back)");
//            InputUtil.displaySeparator();
//
//            Integer choice = InputUtil.readIntInRange("Enter your choice: ", 1, 6);
//
//            switch (choice) {
//                case 1 -> listAllEnrollments();
//                case 2 -> searchEnrollments();
//                case 3 -> enrollNewStudent();
//                case 4 -> processPayment();
//                case 5 -> cancelEnrollment();
//                case 6 -> {
//                    return;
//                }
//            }
//        }
//    }
//
//    /**
//     * List all enrollments
//     */
//    private void listAllEnrollments() {
//        InputUtil.displayHeader("ALL ENROLLMENTS");
//
//        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
//
//        if (enrollments.isEmpty()) {
//            System.out.println("\n❌ No enrollments found.");
//        } else {
//            System.out.println("\nTotal Enrollments: " + enrollments.size());
//            displayEnrollmentTable(enrollments);
//
//            // Display summary statistics
//            displayEnrollmentStatistics(enrollments);
//        }
//
//        InputUtil.waitForEnter("\nPress Enter to continue...");
//    }
//
//    /**
//     * Display enrollment statistics
//     */
//    private void displayEnrollmentStatistics(List<Enrollment> enrollments) {
//        long pendingCount = enrollments.stream()
//                .filter(e -> "PENDING".equals(e.getPaymentStatus()))
//                .count();
//        long paidCount = enrollments.stream()
//                .filter(e -> "PAID".equals(e.getPaymentStatus()))
//                .count();
//        long cancelledCount = enrollments.stream()
//                .filter(e -> "CANCELLED".equals(e.getPaymentStatus()))
//                .count();
//
//        System.out.println("\n╔════════════════════════════════════════╗");
//        System.out.println("║      ENROLLMENT STATISTICS             ║");
//        System.out.println("╠════════════════════════════════════════╣");
//        System.out.printf("║ Total Enrollments : %-18d ║%n", enrollments.size());
//        System.out.printf("║ Pending Payments  : %-18d ║%n", pendingCount);
//        System.out.printf("║ Paid              : %-18d ║%n", paidCount);
//        System.out.printf("║ Cancelled         : %-18d ║%n", cancelledCount);
//        System.out.println("╚════════════════════════════════════════╝");
//    }
//
//    /**
//     * Cancel enrollment
//     */
//    private void cancelEnrollment() {
//        InputUtil.displayHeader("CANCEL ENROLLMENT");
//
//        Integer enrollmentId = InputUtil.readPositiveInt("Enter Enrollment ID to cancel: ");
//        Enrollment enrollment = enrollmentService.getEnrollmentById(enrollmentId);
//
//        if (enrollment == null) {
//            System.out.println("\n❌ Enrollment not found.");
//            InputUtil.waitForEnter("\nPress Enter to continue...");
//            return;
//        }
//
//        System.out.println("\nEnrollment Details:");
//        displayEnrollmentDetails(enrollment);
//
//        if ("CANCELLED".equals(enrollment.getPaymentStatus())) {
//            System.out.println("\n⚠️  This enrollment is already cancelled.");
//            InputUtil.waitForEnter("\nPress Enter to continue...");
//            return;
//        }
//
//        if (InputUtil.readConfirmation("\n⚠️  Are you sure you want to cancel this enrollment?")) {
//            if (enrollmentService.cancelPayment(enrollmentId)) {
//                System.out.println("\n✅ Enrollment cancelled successfully!");
//            } else {
//                System.out.println("\n❌ Failed to cancel enrollment.");
//            }
//        } else {
//            System.out.println("\n❌ Operation cancelled.");
//        }
//
//        InputUtil.waitForEnter("\nPress Enter to continue...");
//    }
//
//    /**
//     * Enroll new student
//     */
//    private void enrollNewStudent() {
//        InputUtil.displayHeader("ENROLL NEW STUDENT");
//
//        // Display available courses
//        System.out.println("\nAvailable Courses:");
//        List<Course> courses = courseService.getCoursesWithPagination(1, 10);
//
//        if (courses.isEmpty()) {
//            System.out.println("❌ No courses available for enrollment.");
//            InputUtil.waitForEnter("\nPress Enter to continue...");
//            return;
//        }
//
//        displaySimpleCourseList(courses);
//
//        Integer courseId = InputUtil.readPositiveInt("\nEnter Course ID: ");
//        Course course = courseService.getCourseById(courseId);
//
//        if (course == null) {
//            System.out.println("\n❌ Course not found.");
//            InputUtil.waitForEnter("\nPress Enter to continue...");
//            return;
//        }
//
//        System.out.println("\nSelected Course: " + course.getCourseName());
//        System.out.println("Price: $" + course.getPrice());
//        System.out.println();
//
//        String studentName = InputUtil.readNonEmptyString("Student Name: ");
//        String email = InputUtil.readNonEmptyString("Email: ");
//        String paymentMethod = InputUtil.readChoice("Payment Method (CREDIT_CARD/DEBIT_CARD/PAYPAL/BANK_TRANSFER): ",
//                "CREDIT_CARD", "DEBIT_CARD", "PAYPAL", "BANK_TRANSFER");
//
//        Enrollment enrollment = new Enrollment(courseId, studentName, email, paymentMethod);
//
//        if (InputUtil.readConfirmation("\nConfirm enrollment?")) {
//            Enrollment createdEnrollment = enrollmentService.enrollStudent(enrollment);
//            if (createdEnrollment != null) {
//                System.out.println("\n✅ Student enrolled successfully!");
//                System.out.println("Enrollment ID: " + createdEnrollment.getEnrollmentId());
//                System.out.println("Payment Status: " + createdEnrollment.getPaymentStatus());
//            } else {
//                System.out.println("\n❌ Failed to enroll student.");
//            }
//        } else {
//            System.out.println("\n❌ Operation cancelled.");
//        }
//
//        InputUtil.waitForEnter("\nPress Enter to continue...");
//    }
//
//    /**
//     * Search enrollments
//     */
//    private void searchEnrollments() {
//        InputUtil.displayHeader("SEARCH ENROLLMENTS");
//
//        System.out.println("Search By:");
//        System.out.println("1. Enrollment ID");
//        System.out.println("2. Course ID");
//        System.out.println("3. Student Name");
//        System.out.println("4. Payment Status");
//        System.out.println("5. Back");
//        InputUtil.displaySeparator();
//
//        Integer choice = InputUtil.readIntInRange("Enter your choice: ", 1, 5);
//
//        List<Enrollment> enrollments = null;
//
//        switch (choice) {
//            case 1 -> {
//                Integer enrollmentId = InputUtil.readPositiveInt("Enter Enrollment ID: ");
//                Enrollment enrollment = enrollmentService.getEnrollmentById(enrollmentId);
//
//                if (enrollment == null) {
//                    System.out.println("\n❌ Enrollment not found.");
//                } else {
//                    System.out.println("\n✅ Enrollment found!");
//                    displayEnrollmentDetails(enrollment);
//                }
//
//                InputUtil.waitForEnter("\nPress Enter to continue...");
//                return;
//            }
//            case 2 -> {
//                Integer courseId = InputUtil.readPositiveInt("Enter Course ID: ");
//                enrollments = enrollmentService.searchByCourseId(courseId);
//            }
//            case 3 -> {
//                String studentName = InputUtil.readNonEmptyString("Enter Student Name (or partial name): ");
//                enrollments = enrollmentService.searchByStudentName(studentName);
//            }
//            case 4 -> {
//                String paymentStatus = InputUtil.readChoice("Enter Payment Status (PENDING/PAID/CANCELLED): ",
//                        "PENDING", "PAID", "CANCELLED");
//                enrollments = enrollmentService.searchByPaymentStatus(paymentStatus);
//            }
//            case 5 -> {
//                return;
//            }
//        }
//
//        if (enrollments != null && !enrollments.isEmpty()) {
//            System.out.println("\n✅ Found " + enrollments.size() + " enrollment(s):");
//            displayEnrollmentTable(enrollments);
//        } else {
//            System.out.println("\n❌ No enrollments found.");
//        }
//
//        InputUtil.waitForEnter("\nPress Enter to continue...");
//    }
//
//    /**
//     * Process payment
//     */
//    private void processPayment() {
//        InputUtil.displayHeader("PROCESS PAYMENT");
//
//        Integer enrollmentId = InputUtil.readPositiveInt("Enter Enrollment ID: ");
//        Enrollment enrollment = enrollmentService.getEnrollmentById(enrollmentId);
//
//        if (enrollment == null) {
//            System.out.println("\n❌ Enrollment not found.");
//            InputUtil.waitForEnter("\nPress Enter to continue...");
//            return;
//        }
//
//        System.out.println("\nEnrollment Details:");
//        displayEnrollmentDetails(enrollment);
//
//        if ("PAID".equals(enrollment.getPaymentStatus())) {
//            System.out.println("\n⚠️  This enrollment has already been paid.");
//            InputUtil.waitForEnter("\nPress Enter to continue...");
//            return;
//        }
//
//        if ("CANCELLED".equals(enrollment.getPaymentStatus())) {
//            System.out.println("\n⚠️  This enrollment has been cancelled.");
//            if (InputUtil.readConfirmation("\nDo you want to reactivate and process payment?")) {
//                // Continue to payment
//            } else {
//                return;
//            }
//        }
//
//        System.out.println("\nPayment Options:");
//        System.out.println("1. Process Payment (Mark as PAID)");
//        System.out.println("2. Cancel Enrollment");
//        System.out.println("0. Back");
//        InputUtil.displaySeparator();
//
//        Integer choice = InputUtil.readIntInRange("Enter your choice: ", 0, 2);
//
//        switch (choice) {
//            case 1 -> {
//                if (InputUtil.readConfirmation("\nConfirm payment processing?")) {
//                    if (enrollmentService.processPayment(enrollmentId)) {
//                        System.out.println("\n✅ Payment processed successfully!");
//                        System.out.println("Enrollment status updated to PAID.");
//                    } else {
//                        System.out.println("\n❌ Failed to process payment.");
//                    }
//                } else {
//                    System.out.println("\n❌ Operation cancelled.");
//                }
//            }
//            case 2 -> {
//                if (InputUtil.readConfirmation("\n⚠️  Confirm enrollment cancellation?")) {
//                    if (enrollmentService.cancelPayment(enrollmentId)) {
//                        System.out.println("\n✅ Enrollment cancelled successfully!");
//                    } else {
//                        System.out.println("\n❌ Failed to cancel enrollment.");
//                    }
//                } else {
//                    System.out.println("\n❌ Operation cancelled.");
//                }
//            }
//        }
//
//        InputUtil.waitForEnter("\nPress Enter to continue...");
//    }
//
//    /**
//     * Display enrollment table
//     */
//    private void displayEnrollmentTable(List<Enrollment> enrollments) {
//        System.out.println("\n┌─────┬────────┬──────────────────────┬──────────────────────┬─────────────┬──────────┐");
//        System.out.println("│ ID  │ Course │ Student Name         │ Email                │ Enroll Date │ Status   │");
//        System.out.println("├─────┼────────┼──────────────────────┼──────────────────────┼─────────────┼──────────┤");
//
//        for (Enrollment enrollment : enrollments) {
//            String courseName = enrollment.getCourseName() != null ?
//                    enrollment.getCourseName() :
//                    "ID:" + enrollment.getCourseId();
//
//            System.out.printf("│ %-3d │ %-6s │ %-20s │ %-20s │ %-11s │ %-8s │%n",
//                    enrollment.getEnrollmentId(),
//                    truncate(courseName, 6),
//                    truncate(enrollment.getStudentName(), 20),
//                    truncate(enrollment.getEmail(), 20),
//                    enrollment.getEnrollDate(),
//                    enrollment.getPaymentStatus());
//        }
//
//        System.out.println("└─────┴────────┴──────────────────────┴──────────────────────┴─────────────┴──────────┘");
//    }
//
//    /**
//     * Display detailed enrollment information
//     */
//    private void displayEnrollmentDetails(Enrollment enrollment) {
//        System.out.println("\n╔════════════════════════════════════════════════════════╗");
//        System.out.println("║                 ENROLLMENT DETAILS                     ║");
//        System.out.println("╠════════════════════════════════════════════════════════╣");
//        System.out.printf("║ Enrollment ID  : %-38d║%n", enrollment.getEnrollmentId());
//        System.out.printf("║ Course         : %-38s║%n",
//                enrollment.getCourseName() != null ? enrollment.getCourseName() : "ID:" + enrollment.getCourseId());
//        System.out.printf("║ Student Name   : %-38s║%n", enrollment.getStudentName());
//        System.out.printf("║ Email          : %-38s║%n", enrollment.getEmail());
//        System.out.printf("║ Enroll Date    : %-38s║%n", enrollment.getEnrollDate());
//        System.out.printf("║ Payment Method : %-38s║%n", enrollment.getPaymentMethod());
//        System.out.printf("║ Payment Status : %-38s║%n", enrollment.getPaymentStatus());
//        System.out.printf("║ Created At     : %-38s║%n", enrollment.getCreatedAt());
//        System.out.printf("║ Updated At     : %-38s║%n", enrollment.getUpdatedAt());
//        System.out.println("╚════════════════════════════════════════════════════════╝");
//    }
//
//    /**
//     * Display simple course list
//     */
//    private void displaySimpleCourseList(List<Course> courses) {
//        System.out.println("\n┌─────┬──────────────────────────────────┬─────────┐");
//        System.out.println("│ ID  │ Course Name                      │ Price   │");
//        System.out.println("├─────┼──────────────────────────────────┼─────────┤");
//
//        for (Course course : courses) {
//            System.out.printf("│ %-3d │ %-32s │ $%-6.2f │%n",
//                    course.getCourseId(),
//                    truncate(course.getCourseName(), 32),
//                    course.getPrice());
//        }
//
//        System.out.println("└─────┴──────────────────────────────────┴─────────┘");
//    }
//
//    /**
//     * Truncate string if too long
//     */
//    private String truncate(String str, int maxLength) {
//        if (str == null) return "";
//        return str.length() > maxLength ? str.substring(0, maxLength - 3) + "..." : str;
//    }
//}


package E_learning.view;

import E_learning.model.Course;
import E_learning.model.Enrollment;
import E_learning.service.CourseService;
import E_learning.service.EnrollmentService;
import E_learning.util.InputUtil;

import java.util.List;

public class EnrollmentView {
    private final EnrollmentService enrollmentService;
    private final CourseService courseService;

    public EnrollmentView() {
        this.enrollmentService = new EnrollmentService();
        this.courseService = new CourseService();
    }

    /**
     * Display enrollment management menu
     */
    public void displayMenu() {
        while (true) {
            InputUtil.displayHeader("ENROLLMENT MANAGEMENT");
            System.out.println("1. List All");
            System.out.println("2. Search");
            System.out.println("3. Add New (Enroll Student)");
            System.out.println("4. Update (Process Payment)");
            System.out.println("5. Delete (Cancel Enrollment)");
            System.out.println("6. Exit (Back)");
            InputUtil.displaySeparator();

            Integer choice = InputUtil.readIntInRange("Enter your choice: ", 1, 6);

            switch (choice) {
                case 1 -> listAllEnrollments();
                case 2 -> searchEnrollments();
                case 3 -> enrollNewStudent();
                case 4 -> processPayment();
                case 5 -> cancelEnrollment();
                case 6 -> {
                    return; // Exit back to main menu
                }
            }
        }
    }

    /**
     * Option 1: List all enrollments
     */
    private void listAllEnrollments() {
        InputUtil.displayHeader("ALL ENROLLMENTS");

        // Get all enrollments from service
        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();

        // Condition: Check if list is empty
        if (enrollments.isEmpty()) {
            System.out.println("\n❌ No enrollments found.");
        } else {
            // Display total count
            System.out.println("\nTotal Enrollments: " + enrollments.size());

            // Display table
            displayEnrollmentTable(enrollments);

            // Display statistics
            displayEnrollmentStatistics(enrollments);
        }

        InputUtil.waitForEnter("\nPress Enter to continue...");
    }

    /**
     * Display enrollment statistics
     */
    private void displayEnrollmentStatistics(List<Enrollment> enrollments) {
        // Count enrollments by payment status
        long pendingCount = enrollments.stream()
                .filter(e -> "PENDING".equals(e.getPaymentStatus()))
                .count();
        long paidCount = enrollments.stream()
                .filter(e -> "PAID".equals(e.getPaymentStatus()))
                .count();
        long cancelledCount = enrollments.stream()
                .filter(e -> "CANCELLED".equals(e.getPaymentStatus()))
                .count();

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      ENROLLMENT STATISTICS             ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.printf("║ Total Enrollments : %-18d ║%n", enrollments.size());
        System.out.printf("║ Pending Payments  : %-18d ║%n", pendingCount);
        System.out.printf("║ Paid              : %-18d ║%n", paidCount);
        System.out.printf("║ Cancelled         : %-18d ║%n", cancelledCount);
        System.out.println("╚════════════════════════════════════════╝");
    }

    /**
     * Option 2: Search enrollments
     */
    private void searchEnrollments() {
        InputUtil.displayHeader("SEARCH ENROLLMENTS");

        // Display search menu
        System.out.println("Search By:");
        System.out.println("1. Enrollment ID");
        System.out.println("2. Course ID");
        System.out.println("3. Student Name");
        System.out.println("4. Payment Status");
        System.out.println("5. Back");
        InputUtil.displaySeparator();

        Integer choice = InputUtil.readIntInRange("Enter your choice: ", 1, 5);

        List<Enrollment> enrollments = null;

        // Switch case for search options
        switch (choice) {
            case 1 -> {
                // Search by Enrollment ID
                Integer enrollmentId = InputUtil.readPositiveInt("Enter Enrollment ID: ");
                Enrollment enrollment = enrollmentService.getEnrollmentById(enrollmentId);

                // Condition: Check if enrollment found
                if (enrollment == null) {
                    System.out.println("\n❌ Enrollment not found.");
                } else {
                    System.out.println("\n✅ Enrollment found!");
                    displayEnrollmentDetails(enrollment);
                }

                InputUtil.waitForEnter("\nPress Enter to continue...");
                return;
            }
            case 2 -> {
                // Search by Course ID
                Integer courseId = InputUtil.readPositiveInt("Enter Course ID: ");
                enrollments = enrollmentService.searchByCourseId(courseId);
            }
            case 3 -> {
                // Search by Student Name
                String studentName = InputUtil.readNonEmptyString("Enter Student Name (or partial name): ");
                enrollments = enrollmentService.searchByStudentName(studentName);
            }
            case 4 -> {
                // Search by Payment Status
                String paymentStatus = InputUtil.readChoice("Enter Payment Status (PENDING/PAID/CANCELLED): ",
                        "PENDING", "PAID", "CANCELLED");
                enrollments = enrollmentService.searchByPaymentStatus(paymentStatus);
            }
            case 5 -> {
                // Back to menu
                return;
            }
        }

        // Condition: Check search results
        if (enrollments != null && !enrollments.isEmpty()) {
            System.out.println("\n✅ Found " + enrollments.size() + " enrollment(s):");
            displayEnrollmentTable(enrollments);
        } else {
            System.out.println("\n❌ No enrollments found.");
        }

        InputUtil.waitForEnter("\nPress Enter to continue...");
    }

    /**
     * Option 3: Enroll new student
     */
    private void enrollNewStudent() {
        InputUtil.displayHeader("ENROLL NEW STUDENT");

        // Display available courses
        System.out.println("\nAvailable Courses:");
        List<Course> courses = courseService.getCoursesWithPagination(1, 10);

        // Condition: Check if courses available
        if (courses.isEmpty()) {
            System.out.println("❌ No courses available for enrollment.");
            InputUtil.waitForEnter("\nPress Enter to continue...");
            return;
        }

        displaySimpleCourseList(courses);

        // Get course selection
        Integer courseId = InputUtil.readPositiveInt("\nEnter Course ID: ");
        Course course = courseService.getCourseById(courseId);

        // Condition: Validate course exists
        if (course == null) {
            System.out.println("\n❌ Course not found.");
            InputUtil.waitForEnter("\nPress Enter to continue...");
            return;
        }

        // Display selected course
        System.out.println("\nSelected Course: " + course.getcourse_name());
        System.out.println("Price: $" + course.getPrice());
        System.out.println();

        // Get student information
        String studentName = InputUtil.readNonEmptyString("Student Name: ");
        String email = InputUtil.readNonEmptyString("Email: ");
        String paymentMethod = InputUtil.readChoice("Payment Method (CREDIT_CARD/DEBIT_CARD/PAYPAL/BANK_TRANSFER): ",
                "CREDIT_CARD", "DEBIT_CARD", "PAYPAL", "BANK_TRANSFER");

        // Create enrollment object
        Enrollment enrollment = new Enrollment(courseId, studentName, email, paymentMethod);

        // Condition: Confirm enrollment
        if (InputUtil.readConfirmation("\nConfirm enrollment?")) {
            Enrollment createdEnrollment = enrollmentService.enrollStudent(enrollment);

            // Condition: Check if enrollment successful
            if (createdEnrollment != null) {
                System.out.println("\n✅ Student enrolled successfully!");
                System.out.println("Enrollment ID: " + createdEnrollment.getEnrollmentId());
                System.out.println("Payment Status: " + createdEnrollment.getPaymentStatus());
            } else {
                System.out.println("\n❌ Failed to enroll student.");
            }
        } else {
            System.out.println("\n❌ Operation cancelled.");
        }

        InputUtil.waitForEnter("\nPress Enter to continue...");
    }

    /**
     * Option 4: Process payment (Update)
     */
    private void processPayment() {
        InputUtil.displayHeader("PROCESS PAYMENT");

        // Get enrollment ID
        Integer enrollmentId = InputUtil.readPositiveInt("Enter Enrollment ID: ");
        Enrollment enrollment = enrollmentService.getEnrollmentById(enrollmentId);

        // Condition: Check if enrollment exists
        if (enrollment == null) {
            System.out.println("\n❌ Enrollment not found.");
            InputUtil.waitForEnter("\nPress Enter to continue...");
            return;
        }

        // Display enrollment details
        System.out.println("\nEnrollment Details:");
        displayEnrollmentDetails(enrollment);

        // Condition: Check if already paid
        if ("PAID".equals(enrollment.getPaymentStatus())) {
            System.out.println("\n⚠️  This enrollment has already been paid.");
            InputUtil.waitForEnter("\nPress Enter to continue...");
            return;
        }

        // Condition: Check if cancelled
        if ("CANCELLED".equals(enrollment.getPaymentStatus())) {
            System.out.println("\n⚠️  This enrollment has been cancelled.");

            // Condition: Ask to reactivate
            if (InputUtil.readConfirmation("\nDo you want to reactivate and process payment?")) {
                // Continue to payment
            } else {
                InputUtil.waitForEnter("\nPress Enter to continue...");
                return;
            }
        }

        // Display payment options
        System.out.println("\nPayment Options:");
        System.out.println("1. Process Payment (Mark as PAID)");
        System.out.println("2. Cancel Enrollment");
        System.out.println("0. Back");
        InputUtil.displaySeparator();

        Integer choice = InputUtil.readIntInRange("Enter your choice: ", 0, 2);

        // Switch case for payment options
        switch (choice) {
            case 1 -> {
                // Process payment
                if (InputUtil.readConfirmation("\nConfirm payment processing?")) {
                    // Condition: Check if payment processed successfully
                    if (enrollmentService.processPayment(enrollmentId)) {
                        System.out.println("\n✅ Payment processed successfully!");
                        System.out.println("Enrollment status updated to PAID.");
                    } else {
                        System.out.println("\n❌ Failed to process payment.");
                    }
                } else {
                    System.out.println("\n❌ Operation cancelled.");
                }
            }
            case 2 -> {
                // Cancel enrollment
                if (InputUtil.readConfirmation("\n⚠️  Confirm enrollment cancellation?")) {
                    // Condition: Check if cancellation successful
                    if (enrollmentService.cancelPayment(enrollmentId)) {
                        System.out.println("\n✅ Enrollment cancelled successfully!");
                    } else {
                        System.out.println("\n❌ Failed to cancel enrollment.");
                    }
                } else {
                    System.out.println("\n❌ Operation cancelled.");
                }
            }
            case 0 -> {
                // Back to menu - do nothing
            }
        }

        InputUtil.waitForEnter("\nPress Enter to continue...");
    }

    /**
     * Option 5: Cancel enrollment (Delete)
     */
    private void cancelEnrollment() {
        InputUtil.displayHeader("CANCEL ENROLLMENT");

        // Get enrollment ID
        Integer enrollmentId = InputUtil.readPositiveInt("Enter Enrollment ID to cancel: ");
        Enrollment enrollment = enrollmentService.getEnrollmentById(enrollmentId);

        // Condition: Check if enrollment exists
        if (enrollment == null) {
            System.out.println("\n❌ Enrollment not found.");
            InputUtil.waitForEnter("\nPress Enter to continue...");
            return;
        }

        // Display enrollment details
        System.out.println("\nEnrollment Details:");
        displayEnrollmentDetails(enrollment);

        // Condition: Check if already cancelled
        if ("CANCELLED".equals(enrollment.getPaymentStatus())) {
            System.out.println("\n⚠️  This enrollment is already cancelled.");
            InputUtil.waitForEnter("\nPress Enter to continue...");
            return;
        }

        // Condition: Confirm cancellation
        if (InputUtil.readConfirmation("\n⚠️  Are you sure you want to cancel this enrollment?")) {
            // Condition: Check if cancellation successful
            if (enrollmentService.cancelPayment(enrollmentId)) {
                System.out.println("\n✅ Enrollment cancelled successfully!");
            } else {
                System.out.println("\n❌ Failed to cancel enrollment.");
            }
        } else {
            System.out.println("\n❌ Operation cancelled.");
        }

        InputUtil.waitForEnter("\nPress Enter to continue...");
    }

    /**
     * Display enrollment table
     */
    private void displayEnrollmentTable(List<Enrollment> enrollments) {
        System.out.println("\n┌─────┬────────┬──────────────────────┬──────────────────────┬─────────────┬──────────┐");
        System.out.println("│ ID  │ Course │ Student Name         │ Email                │ Enroll Date │ Status   │");
        System.out.println("├─────┼────────┼──────────────────────┼──────────────────────┼─────────────┼──────────┤");

        for (Enrollment enrollment : enrollments) {
            // Condition: Display course name or ID
            String courseName = enrollment.getCourseName() != null ?
                    enrollment.getCourseName() :
                    "ID:" + enrollment.getCourseId();

            System.out.printf("│ %-3d │ %-6s │ %-20s │ %-20s │ %-11s │ %-8s │%n",
                    enrollment.getEnrollmentId(),
                    truncate(courseName, 6),
                    truncate(enrollment.getStudentName(), 20),
                    truncate(enrollment.getEmail(), 20),
                    enrollment.getEnrollDate(),
                    enrollment.getPaymentStatus());
        }

        System.out.println("└─────┴────────┴──────────────────────┴──────────────────────┴─────────────┴──────────┘");
    }

    /**
     * Display detailed enrollment information
     */
    private void displayEnrollmentDetails(Enrollment enrollment) {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                 ENROLLMENT DETAILS                     ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.printf("║ Enrollment ID  : %-38d║%n", enrollment.getEnrollmentId());
        System.out.printf("║ Course         : %-38s║%n",
                enrollment.getCourseName() != null ? enrollment.getCourseName() : "ID:" + enrollment.getCourseId());
        System.out.printf("║ Student Name   : %-38s║%n", enrollment.getStudentName());
        System.out.printf("║ Email          : %-38s║%n", enrollment.getEmail());
        System.out.printf("║ Enroll Date    : %-38s║%n", enrollment.getEnrollDate());
        System.out.printf("║ Payment Method : %-38s║%n", enrollment.getPaymentMethod());
        System.out.printf("║ Payment Status : %-38s║%n", enrollment.getPaymentStatus());
        System.out.printf("║ Created At     : %-38s║%n", enrollment.getCreatedAt());
        System.out.printf("║ Updated At     : %-38s║%n", enrollment.getUpdatedAt());
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }

    /**
     * Display simple course list for enrollment
     */
    private void displaySimpleCourseList(List<Course> courses) {
        System.out.println("\n┌─────┬──────────────────────────────────┬─────────┐");
        System.out.println("│ ID  │ Course Name                      │ Price   │");
        System.out.println("├─────┼──────────────────────────────────┼─────────┤");

        for (Course course : courses) {
            System.out.printf("│ %-3d │ %-32s │ $%-6.2f │%n",
                    course.getcourse_id(),
                    truncate(course.getcourse_name(), 32),
                    course.getPrice());
        }

        System.out.println("└─────┴──────────────────────────────────┴─────────┘");
    }

    /**
     * Truncate string if too long
     */
    private String truncate(String str, int maxLength) {
        if (str == null) return "";
        return str.length() > maxLength ? str.substring(0, maxLength - 3) + "..." : str;
    }
}