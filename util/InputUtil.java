package E_learning.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputUtil {
    public static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Read a string input with validation
     */
    public static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Read a non-empty string
     */
    public static String readNonEmptyString(String prompt) {
        String input;
        do {
            input = readString(prompt);
            if (input.isEmpty()) {
                System.out.println("❌ Input cannot be empty. Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }

    /**
     * Read an integer input with validation
     */
    public static Integer readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    return null;
                }
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
            }
        }
    }

    /**
     * Read a positive integer
     */
    public static Integer readPositiveInt(String prompt) {
        Integer value;
        do {
            value = readInt(prompt);
            if (value != null && value <= 0) {
                System.out.println("❌ Please enter a positive number.");
                value = null;
            }
        } while (value == null);
        return value;
    }

    /**
     * Read an integer within a range
     */
    public static Integer readIntInRange(String prompt, int min, int max) {
        Integer value;
        do {
            value = readInt(prompt);
            if (value != null && (value < min || value > max)) {
                System.out.printf("❌ Please enter a number between %d and %d.%n", min, max);
                value = null;
            }
        } while (value == null);
        return value;
    }

    /**
     * Read a BigDecimal input
     */
    public static BigDecimal readBigDecimal(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    return null;
                }
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid decimal number.");
            }
        }
    }

    /**
     * Read a positive BigDecimal
     */
    public static BigDecimal readPositiveBigDecimal(String prompt) {
        BigDecimal value;
        do {
            value = readBigDecimal(prompt);
            if (value != null && value.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("❌ Please enter a positive number.");
                value = null;
            }
        } while (value == null);
        return value;
    }

    /**
     * Read a date input
     */
    public static LocalDate readDate(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + " (yyyy-MM-dd): ");
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    return LocalDate.now();
                }
                return LocalDate.parse(input, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Invalid date format. Please use yyyy-MM-dd.");
            }
        }
    }

    /**
     * Read a choice from options
     */
    public static String readChoice(String prompt, String... options) {
        while (true) {
            String input = readString(prompt).toUpperCase();
            for (String option : options) {
                if (input.equals(option.toUpperCase())) {
                    return option.toUpperCase();
                }
            }
            System.out.print("❌ Invalid choice. Please choose from: ");
            for (int i = 0; i < options.length; i++) {
                System.out.print(options[i]);
                if (i < options.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }

    /**
     * Read yes/no confirmation
     */
    public static boolean readConfirmation(String prompt) {
        String choice = readChoice(prompt + " (Y/N): ", "Y", "N");
        return choice.equals("Y");
    }

    /**
     * Wait for user to press enter
     */
    public static void waitForEnter(String message) {
        System.out.println(message);
        scanner.nextLine();
    }

    /**
     * Clear console (platform-dependent)
     */
    public static void clearConsole() {
        try {
            String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // If clear fails, just print some newlines
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    /**
     * Display a formatted header
     */
    public static void displayHeader(String title) {
        int width = 60;
        String border = "═".repeat(width);
        String padding = " ".repeat((width - title.length() - 2) / 2);

        System.out.println("\n╔" + border + "╗");
        System.out.println("║" + padding + title + padding + (title.length() % 2 == 0 ? " " : "") + "║");
        System.out.println("╚" + border + "╝");
    }

    /**
     * Display a separator line
     */
    public static void displaySeparator() {
        System.out.println("─".repeat(60));
    }

    /**
     * Close scanner (call when application exits)
     */
    public static void closeScanner() {
        scanner.close();
    }

    public static String getText(String s) {
        return s;
    }
}
