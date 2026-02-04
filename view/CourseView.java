//package E_learning.view;
//
//import E_learning.model.Course;
//import E_learning.service.CourseService;
//import E_learning.util.InputUtil;
//
//import java.math.BigDecimal;
//import java.util.List;
//
//public class CourseView {
//    private final CourseService courseService;
//    private static final int PAGE_SIZE = 5;
//
//    public CourseView() {
//        this.courseService = new CourseService();
//    }
//
//    /**
//     * Display course management menu
//     */
//    public void displayMenu() {
//        while (true) {
//            InputUtil.displayHeader("COURSE MANAGEMENT");
//            System.out.println("1. View All Courses (Paginated)");
//            System.out.println("2. Add New Course");
//            System.out.println("3. Update Course");
//            System.out.println("4. Delete Course");
//            System.out.println("5. View Course Details");
//            System.out.println("0. Back to Main Menu");
//            InputUtil.displaySeparator();
//
//            Integer choice = InputUtil.readIntInRange("Enter your choice: ", 0, 5);
//
//            switch (choice) {
//                case 1 -> viewAllCoursesPaginated();
//                case 2 -> addNewCourse();
//                case 3 -> updateCourse();
//                case 4 -> deleteCourse();
//                case 5 -> viewCourseDetails();
//                case 0 -> {
//                    return;
//                }
//            }
//        }
//    }
//
//    /**
//     * View all courses with pagination
//     */
//    private void viewAllCoursesPaginated() {
//        int totalPages = courseService.getTotalPages(PAGE_SIZE);
//        if (totalPages == 0) {
//            System.out.println("\n❌ No courses available.");
//            InputUtil.waitForEnter("\nPress Enter to continue...");
//            return;
//        }
//
//        int currentPage = 1;
//
//        while (true) {
//            InputUtil.displayHeader("COURSES LIST - PAGE " + currentPage + " OF " + totalPages);
//
//            List<Course> courses = courseService.getCoursesWithPagination(currentPage, PAGE_SIZE);
//
//            if (courses.isEmpty()) {
//                System.out.println("No courses found on this page.");
//            } else {
//                displayCourseTable(courses);
//            }
//
//            courseService.displayPaginationInfo(currentPage, PAGE_SIZE);
//
//            System.out.println("\nNavigation:");
//            System.out.println("N - Next Page | P - Previous Page | G - Go to Page | 0 - Exit");
//            InputUtil.displaySeparator();
//
//            String choice = InputUtil.readString("Enter your choice: ").toUpperCase();
//
//            switch (choice) {
//                case "N" -> {
//                    if (currentPage < totalPages) {
//                        currentPage++;
//                    } else {
//                        System.out.println("❌ You are on the last page.");
//                        InputUtil.waitForEnter("\nPress Enter to continue...");
//                    }
//                }
//                case "P" -> {
//                    if (currentPage > 1) {
//                        currentPage--;
//                    } else {
//                        System.out.println("❌ You are on the first page.");
//                        InputUtil.waitForEnter("\nPress Enter to continue...");
//                    }
//                }
//                case "G" -> {
//                    Integer page = InputUtil.readIntInRange("Enter page number: ", 1, totalPages);
//                    currentPage = page;
//                }
//                case "0" -> {
//                    return;
//                }
//                default -> {
//                    System.out.println("❌ Invalid choice.");
//                    InputUtil.waitForEnter("\nPress Enter to continue...");
//                }
//            }
//        }
//    }
//
//    /**
//     * Display course table
//     */
//    private void displayCourseTable(List<Course> courses) {
//        System.out.println("\n┌─────┬──────────────────────┬──────────────────────┬─────────┬──────────┬────────┐");
//        System.out.println("│ ID  │ Course Name          │ Instructor           │ Price   │ Duration │ Level  │");
//        System.out.println("├─────┼──────────────────────┼──────────────────────┼─────────┼──────────┼────────┤");
//
//        for (Course course : courses) {
//            System.out.printf("│ %-3d │ %-20s │ %-20s │ $%-6.2f │ %-6dh  │ %-6s │%n",
//                    course.getCourseId(),
//                    truncate(course.getcourse_name(), 20),
//                    truncate(course.getInstructor(), 20),
//                    course.getPrice(),
//                    course.getDuration(),
//                    course.getLevel());
//        }
//
//        System.out.println("└─────┴──────────────────────┴──────────────────────┴─────────┴──────────┴────────┘");
//    }
//
//    /**
//     * Add new course
//     */
//    private void addNewCourse() {
//        InputUtil.displayHeader("ADD NEW COURSE");
//
//        String courseName = InputUtil.readNonEmptyString("Course Name: ");
//        String description = InputUtil.readNonEmptyString("Description: ");
//        String instructor = InputUtil.readNonEmptyString("Instructor: ");
//        BigDecimal price = InputUtil.readPositiveBigDecimal("Price ($): ");
//        Integer duration = InputUtil.readPositiveInt("Duration (hours): ");
//        String level = InputUtil.readChoice("Level (BEGINNER/INTERMEDIATE/ADVANCED): ",
//                "BEGINNER", "INTERMEDIATE", "ADVANCED");
//
//        Course course = new Course(courseName, description, instructor, price, duration, level);
//
//        if (InputUtil.readConfirmation("\nConfirm to add this course?")) {
//            Course createdCourse = courseService.createCourse(course);
//            if (createdCourse != null) {
//                System.out.println("\n✅ Course added successfully!");
//                System.out.println("Course ID: " + createdCourse.getCourseId());
//            } else {
//                System.out.println("\n❌ Failed to add course.");
//            }
//        } else {
//            System.out.println("\n❌ Operation cancelled.");
//        }
//
//        InputUtil.waitForEnter("\nPress Enter to continue...");
//    }
//
//    /**
//     * Update course
//     */
//    private void updateCourse() {
//        InputUtil.displayHeader("UPDATE COURSE");
//
//        Integer courseId = InputUtil.readPositiveInt("Enter Course ID to update: ");
//        Course course = courseService.getCourseById(courseId);
//
//        if (course == null) {
//            System.out.println("\n❌ Course not found.");
//            InputUtil.waitForEnter("\nPress Enter to continue...");
//            return;
//        }
//
//        System.out.println("\nCurrent Course Information:");
//        displayCourseDetails(course);
//
//        System.out.println("\nEnter new values (press Enter to keep current value):");
//
//        String courseName = InputUtil.readString("Course Name [" + course.getcourse_name() + "]: ");
//        if (!courseName.isEmpty()) course.setCourseName(courseName);
//
//        String description = InputUtil.readString("Description [" + course.getDescription() + "]: ");
//        if (!description.isEmpty()) course.setDescription(description);
//
//        String instructor = InputUtil.readString("Instructor [" + course.getInstructor() + "]: ");
//        if (!instructor.isEmpty()) course.setInstructor(instructor);
//
//        BigDecimal price = InputUtil.readBigDecimal("Price [" + course.getPrice() + "]: ");
//        if (price != null) course.setPrice(price);
//
//        Integer duration = InputUtil.readInt("Duration [" + course.getDuration() + "]: ");
//        if (duration != null) course.setDuration(duration);
//
//        String level = InputUtil.readString("Level [" + course.getLevel() + "] (BEGINNER/INTERMEDIATE/ADVANCED): ");
//        if (!level.isEmpty()) course.setLevel(level.toUpperCase());
//
//        if (InputUtil.readConfirmation("\nConfirm to update this course?")) {
//            if (courseService.updateCourse(course)) {
//                System.out.println("\n✅ Course updated successfully!");
//            } else {
//                System.out.println("\n❌ Failed to update course.");
//            }
//        } else {
//            System.out.println("\n❌ Operation cancelled.");
//        }
//
//        InputUtil.waitForEnter("\nPress Enter to continue...");
//    }
//
//    /**
//     * Delete course
//     */
//    private void deleteCourse() {
//        InputUtil.displayHeader("DELETE COURSE");
//
//        Integer courseId = InputUtil.readPositiveInt("Enter Course ID to delete: ");
//        Course course = courseService.getCourseById(courseId);
//
//        if (course == null) {
//            System.out.println("\n❌ Course not found.");
//            InputUtil.waitForEnter("\nPress Enter to continue...");
//            return;
//        }
//
//        System.out.println("\nCourse to be deleted:");
//        displayCourseDetails(course);
//
//        if (InputUtil.readConfirmation("\n⚠️  Are you sure you want to delete this course?")) {
//            if (courseService.deleteCourse(courseId)) {
//                System.out.println("\n✅ Course deleted successfully!");
//            } else {
//                System.out.println("\n❌ Failed to delete course.");
//            }
//        } else {
//            System.out.println("\n❌ Operation cancelled.");
//        }
//
//        InputUtil.waitForEnter("\nPress Enter to continue...");
//    }
//
//    /**
//     * View course details
//     */
//    private void viewCourseDetails() {
//        InputUtil.displayHeader("COURSE DETAILS");
//
//        Integer courseId = InputUtil.readPositiveInt("Enter Course ID: ");
//        Course course = courseService.getCourseById(courseId);
//
//        if (course == null) {
//            System.out.println("\n❌ Course not found.");
//        } else {
//            displayCourseDetails(course);
//        }
//
//        InputUtil.waitForEnter("\nPress Enter to continue...");
//    }
//
//    /**
//     * Display detailed course information
//     */
//    private void displayCourseDetails(Course course) {
//        System.out.println("\n╔════════════════════════════════════════════════════════╗");
//        System.out.println("║                   COURSE DETAILS                       ║");
//        System.out.println("╠════════════════════════════════════════════════════════╣");
//        System.out.printf("║ Course ID      : %-38d║%n", course.getCourseId());
//        System.out.printf("║ Course Name    : %-38s║%n", course.getcourse_name());
//        System.out.printf("║ Instructor     : %-38s║%n", course.getInstructor());
//        System.out.printf("║ Level          : %-38s║%n", course.getLevel());
//        System.out.printf("║ Price          : $%-37.2f║%n", course.getPrice());
//        System.out.printf("║ Duration       : %-37d hours║%n", course.getDuration());
//        System.out.printf("║ Description    : %-38s║%n", truncate(course.getDescription(), 38));
//        System.out.printf("║ Created At     : %-38s║%n", course.getCreatedAt());
//        System.out.printf("║ Updated At     : %-38s║%n", course.getUpdatedAt());
//        System.out.println("╚════════════════════════════════════════════════════════╝");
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
//


package E_learning.view;

import E_learning.dao.CourseDAO;
import E_learning.model.Course;
import E_learning.service.CourseService;
import E_learning.util.InputUtil;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.math.BigDecimal;
import java.util.List;

public class CourseView {
    private final CourseService courseService;
    private static final int PAGE_SIZE = 5;
    private Object ViewUtil;

    public CourseView() {
        this.courseService = new CourseService();
    }

    /**
     * Display course management menu
     */
    public void displayMenu() {
        while (true) {
            InputUtil.displayHeader("COURSE MANAGEMENT");
            System.out.println("1. View All Courses (Paginated)");
            System.out.println("2. Add New Course");
            System.out.println("3. Update Course");
            System.out.println("4. Delete Course");
            System.out.println("5. View Course Details");
            System.out.println("0. Back to Main Menu");
            InputUtil.displaySeparator();

            Integer choice = InputUtil.readIntInRange("Enter your choice: ", 0, 5);

            switch (choice) {
                case 1 -> viewAllCoursesPaginated();
                case 2 -> addNewCourse();
                case 3 -> courseService.updateCourse();
                case 4 -> courseService.deleteCourse();
                case 5 -> viewCourseDetails();
                case 0 -> {
                    return;
                }
            }
        }
    }

//    private void viewCourseDetails() {
//    }
//
//    private void addNewCourse() {
//    }
//
//    private void viewAllCoursesPaginated() {
//    }

//        while (true) {
//            InputUtil.displayHeader("COURSE MANAGEMENT");
//            System.out.println("1. View All Courses (Paginated)");
//            System.out.println("2. Add New Course");
//            System.out.println("3. Update Course");
//            System.out.println("4. Delete Course");
//            System.out.println("5. View Course Details");
//            System.out.println("0. Back to Main Menu");
//            InputUtil.displaySeparator();
//            Integer choice = InputUtil.readIntInRange("Enter your choice: ", 0, 5);
//            switch (choice) {
//                case 1 -> {
//                    try {
////                        / Option 1: View All Courses (Paginated)
////                 viewAllCoursesPaginated();
//                        List<Course> courses = CourseDAO.findAll();
//                        CourseView.prinltCourseList(Course);
//                    } catch (RuntimeException e) {
//                        CourseView.printHeader(e.getMessage());
//                    }
//                }
//                case 2 -> {
//                    // Option 2: Add a New Course
//                    addNewCourse();
//
//                    ViewUtil.printHeader("Add a new product");
//                    String code = InputUtil.getText("Enter code: ");
//                    String name = InputUtil.getText("Enter name: ");
//                    BigDecimal price = InputUtil.getMoney("Enter price: ");
//                    Integer qty = InputUtil.getInteger("Enter qty: ");
//
//                    // Create a new product object
//                    Course newCourse = new Course(code, name, price, qty, false);
//
//                    try {
//                        int affectedRow = CourseDAO.insert(newCourse);
//                        if (affectedRow > 0) {
//                            ViewUtil.printHeader("Insert a new product successfully..!");
//                        } else {
//                            ViewUtil.printHeader("Insert operation is not affected");
//                        }
//                    } catch (RuntimeException e) {
//                        ViewUtil.printHeader(e.getMessage());
//                    }
//                }
//
//                }
//                case 3 -> {
//                    // Option 3: Update an existing Course
//                    updateCourse();
//
//                    ViewUtil.printHeader("Update a product by code");
//                    String code = InputUtil.getText("Enter code: ");
//                    String name = InputUtil.getText("Enter name: ");
//                    BigDecimal price = InputUtil.getMoney("Enter price: ");
//                    Integer qty = InputUtil.getInteger("Enter qty: ");
//
//                    Course updateCourse = new Course();
//                    updateCourse.setCourseName(name);
//                    updateCourse.setPrice(price);
//                    updateCourse.setQty(qty);
//
//                    try {
//                        int affectedRow = CourseDAO.updateByCode(code, updateCourse);
//                        if (affectedRow > 0)
//                            ViewUtil.printHeader("Product updated successfully");
//                        else
//                            ViewUtil.printHeader("Product update failed..!");
//                    } catch (RuntimeException e) {
//                        ViewUtil.printHeader(e.getMessage());
//                    }
//
//
//
//                }
//                case 4 -> {
//                    // Option 4: Delete a Course
//                    deleteCourse();
//                    ViewUtil.printHeader("Delete a product by code");
//                    String code = InputUtil.getText("Enter code: ");
//                    try {
//                        String confirmation = InputUtil.getText("Are you sure to delete? [Y/n]");
//                        if (confirmation.equalsIgnoreCase("y")) {
//                            int affectedRow = CourseDAO.deleteByCode(code);
//                            if (affectedRow > 0) {
//                                ViewUtil.printHeader("Deleted product successfully..!");
//                            } else {
//                                ViewUtil.printHeader("Deleted operation is not affected");
//                            }
//                        } else {
//                            ViewUtil.printHeader("Delete operation cancelled");
//                        }
//                    } catch (RuntimeException e) {
//                        ViewUtil.printHeader(e.getMessage());
//                    }
//                }
//                }
//
//                case 5 -> {
//
//                case 0 -> System.exit(0);
//
//
//                default -> { System.out.println("Invalid menu");
//                    // Handle invalid input
//                    System.out.println("❌ Invalid choice. Please try again.");
//                }
//            }
//        }
//    }
//
    /**
     * View all courses with pagination
     */
    private void viewAllCoursesPaginated() {
        int totalPages = courseService.getTotalPages(PAGE_SIZE);
        if (totalPages == 0) {
            System.out.println("\n❌ No courses available.");
            InputUtil.waitForEnter("\nPress Enter to continue...");
            return;
        }

        int currentPage = 1;

        while (true) {
            InputUtil.displayHeader("COURSES LIST - PAGE " + currentPage + " OF " + totalPages);

            List<Course> courses = courseService.getCoursesWithPagination(currentPage, PAGE_SIZE);

            if (courses.isEmpty()) {
                System.out.println("No courses found on this page.");
            } else {
                displayCourseTable(courses);
            }

            courseService.displayPaginationInfo(currentPage, PAGE_SIZE);

            System.out.println("\nNavigation:");
            System.out.println("N - Next Page | P - Previous Page | G - Go to Page | 0 - Exit");
            InputUtil.displaySeparator();

            String choice = InputUtil.readString("Enter your choice: ").toUpperCase();

            switch (choice) {
                case "N" -> {
                    if (currentPage < totalPages) {
                        currentPage++;
                    } else {
                        System.out.println("❌ You are on the last page.");
                        InputUtil.waitForEnter("\nPress Enter to continue...");
                    }
                }
                case "P" -> {
                    if (currentPage > 1) {
                        currentPage--;
                    } else {
                        System.out.println("❌ You are on the first page.");
                        InputUtil.waitForEnter("\nPress Enter to continue...");
                    }
                }
                case "G" -> {
                    Integer page = InputUtil.readIntInRange("Enter page number: ", 1, totalPages);
                    currentPage = page;
                }
                case "0" -> {
                    return;
                }
                default -> {
                    System.out.println("❌ Invalid choice.");
                    InputUtil.waitForEnter("\nPress Enter to continue...");
                }
            }
        }
    }
//
    /**
     * Display course table
     */
    private void displayCourseTable(List<Course> courses) {
        System.out.println("\n┌─────┬──────────────────────┬──────────────────────┬─────────┬──────────┬────────┐");
        System.out.println("│ ID  │ Course Name          │ Instructor           │ Price   │ Duration │ Level  │");
        System.out.println("├─────┼──────────────────────┼──────────────────────┼─────────┼──────────┼────────┤");

        for (Course course : courses) {
            System.out.printf("│ %-3d │ %-20s │ %-20s │ $%-6.2f │ %-6dh  │ %-6s │%n",
                    course.getcourse_id(),
                    truncate(course.getcourse_name(), 20),
                    truncate(course.getInstructor(), 20),
                    course.getPrice(),
                    course.getDuration(),
                    course.getLevel());
        }

        System.out.println("└─────┴──────────────────────┴──────────────────────┴─────────┴──────────┴────────┘");
    }

    /**
     * Add new course
     */
    private void addNewCourse() {
        InputUtil.displayHeader("ADD NEW COURSE");

        String courseName = InputUtil.readNonEmptyString("Course Name: ");
        String description = InputUtil.readNonEmptyString("Description: ");
        String instructor = InputUtil.readNonEmptyString("Instructor: ");
        BigDecimal price = InputUtil.readPositiveBigDecimal("Price ($): ");
        Integer duration = InputUtil.readPositiveInt("Duration (hours): ");
        String level = InputUtil.readChoice("Level (BEGINNER/INTERMEDIATE/ADVANCED): ",
                "BEGINNER", "INTERMEDIATE", "ADVANCED");

        Course course = new Course(courseName, description, instructor, price, duration, level);

        if (InputUtil.readConfirmation("\nConfirm to add this course?")) {
            Course createdCourse = courseService.createCourse(course);
            if (createdCourse != null) {
                System.out.println("\n✅ Course added successfully!");
                System.out.println("Course ID: " + createdCourse.getcourse_name());
            } else {
                System.out.println("\n❌ Failed to add course.");
            }
        } else {
            System.out.println("\n❌ Operation cancelled.");
        }

        InputUtil.waitForEnter("\nPress Enter to continue...");
    }

    /**
     * Update course
     */
    private void updateCourse() {
        InputUtil.displayHeader("UPDATE COURSE");

        Integer courseId = InputUtil.readPositiveInt("Enter Course ID to update: ");
        Course course = courseService.getCourseById(courseId);

        if (course == null) {
            System.out.println("\n❌ Course not found.");
            InputUtil.waitForEnter("\nPress Enter to continue...");
            return;
        }

        System.out.println("\nCurrent Course Information:");
        displayCourseDetails(course);

        System.out.println("\nEnter new values (press Enter to keep current value):");

        String courseName = InputUtil.readString("Course Name [" + course.getcourse_name() + "]: ");
        if (!courseName.isEmpty()) course.setcourse_name(courseName);

        String description = InputUtil.readString("Description [" + course.getDescription() + "]: ");
        if (!description.isEmpty()) course.setDescription(description);

        String instructor = InputUtil.readString("Instructor [" + course.getInstructor() + "]: ");
        if (!instructor.isEmpty()) course.setInstructor(instructor);

        BigDecimal price = InputUtil.readBigDecimal("Price [" + course.getPrice() + "]: ");
        if (price != null) course.setPrice(price);

        Integer duration = InputUtil.readInt("Duration [" + course.getDuration() + "]: ");
        if (duration != null) course.setDuration(duration);

        String level = InputUtil.readString("Level [" + course.getLevel() + "] (BEGINNER/INTERMEDIATE/ADVANCED): ");
        if (!level.isEmpty()) course.setLevel(level.toUpperCase());

        if (InputUtil.readConfirmation("\nConfirm to update this course?")) {
            if (courseService.updateCourse(course)) {
                System.out.println("\n✅ Course updated successfully!");
            } else {
                System.out.println("\n❌ Failed to update course.");
            }
        } else {
            System.out.println("\n❌ Operation cancelled.");
        }

        InputUtil.waitForEnter("\nPress Enter to continue...");
    }

    /**
     * Delete course
     */
    private void deleteCourse() {
        InputUtil.displayHeader("DELETE COURSE");

        Integer courseId = InputUtil.readPositiveInt("Enter Course ID to delete: ");
        Course course = courseService.getCourseById(courseId);

        if (course == null) {
            System.out.println("\n❌ Course not found.");
            InputUtil.waitForEnter("\nPress Enter to continue...");
            return;
        }

        System.out.println("\nCourse to be deleted:");
        displayCourseDetails(course);

        if (InputUtil.readConfirmation("\n⚠️  Are you sure you want to delete this course?")) {
            if (courseService.deleteCourse(courseId)) {
                System.out.println("\n✅ Course deleted successfully!");
            } else {
                System.out.println("\n❌ Failed to delete course.");
            }
        } else {
            System.out.println("\n❌ Operation cancelled.");
        }

        InputUtil.waitForEnter("\nPress Enter to continue...");
    }

    /**
     * View course details
     */
    private void viewCourseDetails() {
        InputUtil.displayHeader("COURSE DETAILS");

        Integer courseId = InputUtil.readPositiveInt("Enter Course ID: ");
        Course course = courseService.getCourseById(courseId);

        if (course == null) {
            System.out.println("\n❌ Course not found.");
        } else {
            displayCourseDetails(course);
        }

        InputUtil.waitForEnter("\nPress Enter to continue...");
    }

    /**
     * Display detailed course information
     */
    private void displayCourseDetails(Course course) {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                   COURSE DETAILS                       ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.printf("║ Course ID      : %-38d║%n", course.getcourse_id());
        System.out.printf("║ Course Name    : %-38s║%n", course.getcourse_name());
        System.out.printf("║ Instructor     : %-38s║%n", course.getInstructor());
        System.out.printf("║ Level          : %-38s║%n", course.getLevel());
        System.out.printf("║ Price          : $%-37.2f║%n", course.getPrice());
        System.out.printf("║ Duration       : %-37d hours║%n", course.getDuration());
        System.out.printf("║ Description    : %-38s║%n", truncate(course.getDescription(), 38));
        System.out.printf("║ Created At     : %-38s║%n", course.getCreatedAt());
        System.out.printf("║ Updated At     : %-38s║%n", course.getUpdatedAt());
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }

    /**
     * Truncate string if too long
     */
    private String truncate(String str, int maxLength) {
        if (str == null) return "";
        return str.length() > maxLength ? str.substring(0, maxLength - 3) + "..." : str;
    }
}
        class ViewUtil {

            public static void printMenu() {
                CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
                Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
                table.setColumnWidth(0, 50, 100);
                table.addCell("Application Menu", cellStyle);
                table.addCell("1)List All  2)Search  3)Add new  4)Update", cellStyle);
                table.addCell("5)Delete  0)Exit", cellStyle);
                print(table.render(), true);
            }

            public static void print(String text, boolean isNewLine) {
                if (isNewLine)
                    System.out.println(text);
                else
                    System.out.print(text);
            }

            public static void printHeader(String text) {
                Table table = new Table(1,
                        BorderStyle.UNICODE_ROUND_BOX_WIDE);
                table.addCell(text);
                print(table.render(), true);
            }

            public static void printProductList(List<Course> courses) {
                // 1. Create table with 6 columns and border style
                Table table = new Table(6, BorderStyle.UNICODE_ROUND_BOX_WIDE);

                // 2. Add table header
                table.addCell("ID");
                table.addCell("CODE");
                table.addCell("NAME");
                table.addCell("PRICE");
                table.addCell("QTY");
                table.addCell("IS_DELETED");

                // 3. Add table data
                for (Course obj : courses) {
                    table.addCell(obj.getcourse_name().toString());
                    table.addCell(obj.getDescription());
                    table.addCell(obj.getInstructor());
                    table.addCell(obj.getLevel());
                    table.addCell(obj.toString());
                    table.addCell(obj.getPrice().toString());
                    table.addCell(obj.getDuration().toString());
                }

                // 4. Render table
                print(table.render(), true);


            }

        }



