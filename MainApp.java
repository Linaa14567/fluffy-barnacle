package E_learning;

import E_learning.config.Dbconfig;
import E_learning.util.InputUtil;
//import E_learning.view.ConsoleView;
import E_learning.view.CourseView;
import E_learning.view.EnrollmentView;
//import config.DbConfig;

import java.sql.Connection;

public class MainApp {
    private final CourseView courseView;
    private final EnrollmentView enrollmentView;

    public MainApp() {
        this.courseView = new CourseView();
        this.enrollmentView = new EnrollmentView();
    }

    /**
     * Display main menu
     */
    public void displayMainMenu() {
        while (true) {
            InputUtil.displayHeader("COURSE MANAGEMENT SYSTEM");
            System.out.println("1. Course Management");
            System.out.println("2. Enrollment Management");
            System.out.println("3. Exit");
            InputUtil.displaySeparator();

            Integer choice = InputUtil.readIntInRange("Enter your choice: ", 1, 3);

            switch (choice) {
                case 1 -> courseView.displayMenu();
                case 2 -> enrollmentView.displayMenu();
                case 3 -> {
                    if (InputUtil.readConfirmation("\nAre you sure you want to exit?")) {
                        System.out.println("\n✅ Thank you for using Course Management System!");
                        System.out.println("Goodbye! 👋\n");
                        InputUtil.closeScanner();
                        System.exit(0);
                    }
                }
            }
        }
    }

    /**
     * Main method
     */
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                                                        ║");
        System.out.println("║          COURSE MANAGEMENT SYSTEM v1.0                 ║");
        System.out.println("║                                                        ║");
        System.out.println("║          Welcome to Course Management System!          ║");
        System.out.println("║                                                        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        System.out.println("\n🔗 Connecting to database...");

        try {
            // Test database connection
            Dbconfig dbConfig = (Dbconfig) Dbconfig.getInstance();
            Connection conn = dbConfig.init();

            if (conn != null) {
                System.out.println("✅ Database connection successful!");
                dbConfig.closeConnection(conn);

                // Wait a moment
                Thread.sleep(1000);

                // Start the application
                MainApp app = new MainApp();
                app.displayMainMenu();
            } else {
                System.err.println("❌ Failed to connect to database.");
                System.err.println("Please check your database configuration in DbConfig.java");
            }
        } catch (Exception e) {
            System.err.println("❌ Error starting application: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
