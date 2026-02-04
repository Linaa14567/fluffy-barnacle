package E_learning.service;

import E_learning.config.Dbconfig;
import E_learning.dao.impl.CourseDAOImpl;
import E_learning.model.Course;
import E_learning.model.Enrollment;
import E_learning.util.InputUtil;

import javax.swing.plaf.ViewportUI;
import javax.swing.text.View;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static E_learning.util.InputUtil.scanner;

public class CourseService {
    private static CourseDAOImpl courseDAO = null;

    public CourseService() {
        this.courseDAO = new CourseDAOImpl();
    }

    /**
     * Create a new course
     */
    public Course createCourse(Course course) {
        // Validation
        if (course.getcourse_name() == null || course.getcourse_name().trim().isEmpty()) {
            System.err.println("Course name is required");
            return null;
        }

        if (course.getPrice() == null || course.getPrice().doubleValue() < 0) {
            System.err.println("Valid price is required");
            return null;
        }

        return courseDAO.create(course);
    }

    /**
     * Get course by ID
     */
    public static Course getCourseById(Integer id) {
        if (id == null || id <= 0) {
            System.err.println("Invalid course ID");
            return null;
        }
        return courseDAO.getById(id);
    }

    /**
     * Update course
     */
    public static boolean updateCourse(Course course) {
        if (course.getcourse_id() == null || course.getcourse_id() <= 0) {
            System.err.println("Invalid course ID");
            return false;
        }

        // Check if course exists
        Course existingCourse = courseDAO.getById(course.getcourse_id());
        if (existingCourse == null) {
            System.err.println("Course not found");
            return false;
        }

        return courseDAO.update(course);
    }

    /**
     * Delete course (soft delete)
     */
    public boolean deleteCourse(Integer id) {
        if (id == null || id <= 0) {
            System.err.println("Invalid course ID");
            return false;
        }

        Course course = courseDAO.getById(id);
        if (course == null) {
            System.err.println("Course not found");
            return false;
        }

        return courseDAO.delete(id);
    }

    /**
     * Get courses with pagination
     */
    public List<Course> getCoursesWithPagination(int page, int pageSize) {
        if (page < 1) {
            page = 1;
        }
        if (pageSize < 1) {
            pageSize = 10;
        }

        return courseDAO.getAllWithPagination(page, pageSize);
    }

    /**
     * Get total number of courses
     */
    public int getTotalCourses() {
        return courseDAO.getTotalCount();
    }

    /**
     * Get total number of pages
     */
    public int getTotalPages(int pageSize) {
        int totalCourses = getTotalCourses();
        return (int) Math.ceil((double) totalCourses / pageSize);
    }

    public void displayPaginationInfo(int currentPage, int pageSize) {
    }

    public void updateCourse() {
        InputUtil.displayHeader("UPDATE COURSE");

        // 1. ទទួល Course ID ពីអ្នកប្រើ
        Integer courseId = InputUtil.readPositiveInt("Enter Course ID to update: ");

        // 2. ទាញ Course ពី Database តាម ID
        Course course = CourseService.getCourseById(courseId);

        // 3. ប្រសិនបើរកមិនឃើញ
        if (course == null) {
            System.out.println("\n❌ Course not found.");
            InputUtil.waitForEnter("\nPress Enter to continue...");
            return;
        }

        // 4. បង្ហាញព័ត៌មាន Course បច្ចុប្បន្ន
        System.out.println("\nCurrent Course Information:");
        displayCourseDetails(course);

        System.out.println("\nEnter new values (press Enter to keep current value):");

        // 5. Update Course Name
        String courseName = InputUtil.readString(
                "Course Name [" + course.getcourse_name() + "]: ");
        if (!courseName.isEmpty()) {
            course.setcourse_name(courseName);
        }

        // 6. Update Description
        String description = InputUtil.readString(
                "Description [" + course.getDescription() + "]: ");
        if (!description.isEmpty()) {
            course.setDescription(description);
        }

        // 7. Update Instructor
        String instructor = InputUtil.readString(
                "Instructor [" + course.getInstructor() + "]: ");
        if (!instructor.isEmpty()) {
            course.setInstructor(instructor);
        }

        // 8. Update Price
        BigDecimal price = InputUtil.readBigDecimal(
                "Price [" + course.getPrice() + "]: ");
        if (price != null) {
            course.setPrice(price);
        }

        // 9. Update Duration
        Integer duration = InputUtil.readInt(
                "Duration [" + course.getDuration() + "]: ");
        if (duration != null) {
            course.setDuration(duration);
        }

        // 10. Update Level
        String level = InputUtil.readString(
                "Level [" + course.getLevel() + "] (BEGINNER/INTERMEDIATE/ADVANCED): ");
        if (!level.isEmpty()) {
            course.setLevel(level.toUpperCase());
        }

        // 11. Confirm update
        if (InputUtil.readConfirmation("\nConfirm to update this course?")) {

            boolean updated = CourseService.updateCourse(course);

            if (updated) {
                System.out.println("\n✅ Course updated successfully!");
            } else {
                System.out.println("\n❌ Failed to update course.");
            }
        } else {
            System.out.println("\n❌ Operation cancelled.");
        }

        InputUtil.waitForEnter("\nPress Enter to continue...");
    }

    private void displayCourseDetails(Course course) {
    }


    public void deleteCourse() {
    }

    /**
     * Display pagination info
     */
//    public void displayPaginationInfo(int currentPage, int pageSize) {
//        int totalCourses = getTotalCourses();
//        int totalPages = getTotalPages(pageSize);
//
//        System.out.println("\n╔════════════════════════════════════════╗");
//        System.out.println("║         PAGINATION INFO                ║");
//        System.out.println("╠════════════════════════════════════════╣");
//        System.out.printf("║ Page: %d of %d%n", currentPage, totalPages);
//        System.out.printf("║ Total Courses: %d%n", totalCourses);
//        System.out.printf("║ Showing: %d courses per page%n", pageSize);
//        System.out.println("╚════════════════════════════════════════╝");
//
//        public void searchEnrollments(List<Enrollment> enrollments, Scanner scanner) {
//
//            boolean back = false;
//
//            while (!back) {
//
//                System.out.println("\n╔════════════════════════════════════════════════════════════╗");
//                System.out.println("║                    SEARCH ENROLLMENTS                     ║");
//                System.out.println("╚════════════════════════════════════════════════════════════╝");
//                System.out.println("Search By:");
//                System.out.println("1. Enrollment ID");
//                System.out.println("2. Course ID");
//                System.out.println("3. Student Name");
//                System.out.println("4. Payment Status");
//                System.out.println("5. Back");
//                System.out.println("────────────────────────────────────────────────────────────");
//                System.out.print("Enter your choice: ");
//
//                String choice = scanner.nextLine().trim();
//
//                List<Enrollment> results = new ArrayList<>();
//
//                try {
//                    switch (choice) {
//                        case "1":
//                            // Search by Enrollment ID
//                            System.out.print("Enter Enrollment ID: ");
//                            int enrollmentId = Integer.parseInt(scanner.nextLine());
//                            for (Enrollment e : enrollments) {
//                                if (e.getId() == enrollmentId) {
//                                    results.add(e);
//                                }
//                            }
//                            break;
//
//                        case "2":
//                            // Search by Course ID
//                            System.out.print("Enter Course ID: ");
//                            int courseId = Integer.parseInt(scanner.nextLine());
//                            for (Enrollment e : enrollments) {
//                                if (e.getcourse_id() == courseId) {
//                                    results.add(e);
//                                }
//                            }
//                            break;
//
//                        case "3":
//                            // Search by Student Name (partial match, case-insensitive)
//                            System.out.print("Enter Student Name (or partial name): ");
//                            String studentName = scanner.nextLine().trim().toLowerCase();
//                            for (Enrollment e : enrollments) {
//                                if (e.getStudentName().toLowerCase().contains(studentName)) {
//                                    results.add(e);
//                                }
//                            }
//                            break;
//
//                        case "4":
//                            // Search by Payment Status (pending, paid, failed)
//                            System.out.print("Enter Payment Status (pending/paid/failed): ");
//                            String status = scanner.nextLine().trim().toLowerCase();
//                            for (Enrollment e : enrollments) {
//                                if (e.getStatus().toLowerCase().equals(status)) {
//                                    results.add(e);
//                                }
//                            }
//                            break;
//
//                        case "5":
//                            back = true;
//                            continue;
//
//                        default:
//                            System.out.println("❌ Invalid choice.");
//                            continue;
//                    }
//
//                    // Display results
//                    if (results.isEmpty()) {
//                        System.out.println("❌ No enrollments found.");
//                    } else {
//                        System.out.println("\n┌─────┬────────┬──────────────────────┬──────────────────────┬─────────────┬──────────┐");
//                        System.out.println("│ ID  │ Course │ Student Name         │ Email                │ Enroll Date │ Status   │");
//                        System.out.println("├─────┼────────┼──────────────────────┼──────────────────────┼─────────────┼──────────┤");
//                        for (Enrollment e : results) {
//                            System.out.printf("│ %-3d │ %-6s │ %-20s │ %-20s │ %-11s │ %-8s │%n",
//                                    e.getId(), e.getCourseShortName(), e.getStudentName(), e.getEmail(),
//                                    e.getEnrollDate(), e.getStatus());
//                        }
//                        System.out.println("└─────┴────────┴──────────────────────┴──────────────────────┴─────────────┴──────────┘");
//                    }
//
//                } catch (NumberFormatException ex) {
//                    System.out.println("❌ Invalid input. Please enter a valid number.");
//                } catch (Exception ex) {
//                    System.out.println("Error searching enrollments: " + ex.getMessage());
//                }
//
//                System.out.println("\nPress Enter to continue...");
//                scanner.nextLine();
//            }
//        }


    public class EnrollmentManager {

        // Display Pagination Info
        public void displayPaginationInfo(int currentPage, int pageSize) {
            int totalCourses = getTotalCourses();
            int totalPages = getTotalPages(pageSize);

            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║         PAGINATION INFO                ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.printf("║ Page: %d of %d%n", currentPage, totalPages);
            System.out.printf("║ Total Courses: %d%n", totalCourses);
            System.out.printf("║ Showing: %d courses per page%n", pageSize);
            System.out.println("╚════════════════════════════════════════╝");
        }

        // Search Enrollments
        public void searchEnrollments(List<Enrollment> enrollments, Scanner scanner) {

            boolean back = false;

            while (!back) {

                System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                System.out.println("║                    SEARCH ENROLLMENTS                     ║");
                System.out.println("╚════════════════════════════════════════════════════════════╝");
                System.out.println("Search By:");
                System.out.println("1. Enrollment ID");
                System.out.println("2. Course ID");
                System.out.println("3. Student Name");
                System.out.println("4. Payment Status");
                System.out.println("5. Back");
                System.out.println("────────────────────────────────────────────────────────────");
                System.out.print("Enter your choice: ");

                String choice = scanner.nextLine().trim();
                List<Enrollment> results = new ArrayList<>();

                try {
                    switch (choice) {
                        case "1":
                            System.out.print("Enter Enrollment ID: ");
                            int enrollmentId = Integer.parseInt(scanner.nextLine());
                            for (Enrollment e : enrollments) {
                                if (e.getId() == enrollmentId) {
                                    results.add(e);
                                }
                            }
                            break;

                        case "2":
                            System.out.print("Enter Course ID: ");
                            int courseId = Integer.parseInt(scanner.nextLine());
                            for (Enrollment e : enrollments) {
                                if (e.getCourseId() == courseId) {
                                    results.add(e);
                                }
                            }
                            break;

                        case "3":
                            System.out.print("Enter Student Name (or partial name): ");
                            String studentName = scanner.nextLine().trim().toLowerCase();
                            for (Enrollment e : enrollments) {
                                if (e.getStudentName().toLowerCase().contains(studentName)) {
                                    results.add(e);
                                }
                            }
                            break;

                        case "4":
                            System.out.print("Enter Payment Status (pending/paid/failed): ");
                            String status = scanner.nextLine().trim().toLowerCase();
                            for (Enrollment e : enrollments) {
                                if (e.getStatus().toLowerCase().equals(status)) {
                                    results.add(e);
                                }
                            }
                            break;

                        case "5":
                            back = true;
                            continue;

                        default:
                            System.out.println("❌ Invalid choice.");
                            continue;
                    }

                    // Display results
                    if (results.isEmpty()) {
                        System.out.println("❌ No enrollments found.");
                    } else {
                        System.out.println("\n┌─────┬────────┬──────────────────────┬──────────────────────┬─────────────┬──────────┐");
                        System.out.println("│ ID  │ Course │ Student Name         │ Email                │ Enroll Date │ Status   │");
                        System.out.println("├─────┼────────┼──────────────────────┼──────────────────────┼─────────────┼──────────┤");
                        for (Enrollment e : results) {
                            System.out.printf("│ %-3d │ %-6s │ %-20s │ %-20s │ %-11s │ %-8s │%n",
                                    e.getId(), e.getCourseShortName(), e.getStudentName(), e.getEmail(),
                                    e.getEnrollDate(), e.getStatus());
                        }
                        System.out.println("└─────┴────────┴──────────────────────┴──────────────────────┴─────────────┴──────────┘");
                    }

                } catch (NumberFormatException ex) {
                    System.out.println("❌ Invalid input. Please enter a valid number.");
                } catch (Exception ex) {
                    System.out.println("Error searching enrollments: " + ex.getMessage());
                }

                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        // Dummy methods to compile
        private int getTotalCourses() { return 10; }
        private int getTotalPages(int pageSize) { return 2; }
    }




//        System.out.print("Enter page number: ");
//        String input = scanner.nextLine();
//
//        try {
//            int page = Integer.parseInt(input);
//
//            if (page >= 1 && page <= totalPages) {
//                currentPage = page;
//            } else {
//                System.out.println("❌ Please enter a number between 1 and " + totalPages);
//            }
//
//        } catch (NumberFormatException e) {
//            System.out.println("❌ Invalid input. Please enter a valid number.");
//        }

        class PaginationUI {

            private int currentPage = 1;
            private int totalPages = 2;
            private boolean exit = false;

            public void start() {

                while (!exit) {
                    showPaginationInfo();
                    showMenu();

                    System.out.print("Enter your choice: ");
                    String choice = scanner.nextLine().toUpperCase();

                    switch (choice) {
                        case "N":
                            if (currentPage < totalPages) currentPage++;
                            else System.out.println("❌ You are on the last page.");
                            break;

                        case "P":
                            if (currentPage > 1) currentPage--;
                            else System.out.println("❌ You are on the first page.");
                            break;

                        case "G":
                            goToPage(totalPages);
                            break;

                        case "0":
                            exit = true;
                            break;

                        default:
                            System.out.println("❌ Invalid choice.");
                    }
                }
            }

            private void showMenu() {
            }

            private void showPaginationInfo() {
            }

            private void goToPage(int totalPages) {
                System.out.print("Enter page number (1 - " + totalPages + "): ");
                String input = scanner.nextLine();

                try {
                    int page = Integer.parseInt(input);
                    if (page >= 1 && page <= totalPages) {
                        currentPage = page;
                    } else {
                        System.out.println("❌ Invalid page range.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("❌ Invalid input.");
                }
            }
        }


//    public Course getById(Integer id) {
//        String sql = "SELECT * FROM courses WHERE course_id = ? AND is_deleted = 0";
//
//        try (Connection conn = Dbconfig.init();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//
//            pstmt.setInt(1, id);
//            ResultSet rs = pstmt.executeQuery();
//
//            if (rs.next()) {
//                Course course = new Course();
//                course.setcourse_id(rs.getInt("course_id"));
//                course.setcourse_name(rs.getString("course_name"));
//                course.setDescription(rs.getString("description"));
//                course.setInstructor(rs.getString("instructor"));
//                course.setPrice(rs.getBigDecimal("price"));
//                course.setDuration(rs.getInt("duration"));
//                course.setLevel(rs.getString("level"));
//                return course;
//            }
//        } catch (SQLException e) {
//            System.out.println("Error: " + e.getMessage());
//        }
//        return null;
//    }


    public Course getById(Integer id) {
        String sql = "SELECT * FROM courses WHERE course_id = ? AND is_deleted = 0";

        try (Connection conn = Dbconfig.init();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Course course = new Course();
                course.setcourse_id(rs.getInt("course_id"));
                course.setcourse_name(rs.getString("course_name"));
                course.setDescription(rs.getString("description"));
                course.setInstructor(rs.getString("instructor"));
                course.setPrice(rs.getBigDecimal("price"));
                course.setDuration(rs.getInt("duration"));
                course.setLevel(rs.getString("level"));
                return course;
            }

        } catch (SQLException e) {
            System.out.println("❌ Error get course by id: " + e.getMessage());
        }
        return null;
    }






}

    
    
