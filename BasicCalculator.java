import java.util.Scanner;
import java.util.InputMismatchException;

public class BasicCalculator {

    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Adds two numbers
     */
    public static double add(double a, double b) {
        return a + b;
    }

    /**
     * Subtracts second number from first
     */
    public static double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Multiplies two numbers
     */
    public static double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Divides first number by second
     * @throws ArithmeticException if divisor is zero
     */
    public static double divide(double a, double b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return a / b;

    }

    /**
     * Calculates remainder of division
     * @throws ArithmeticException if divisor is zero
     */
    public static double modulo(double a, double b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Cannot calculate modulo by zero!");
        }
        return a % b;
    }

    /**
     * Calculates power (a^b)
     */
    public static double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public static double getNumberInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear the invalid input
            }
        }
    }

    /**
     * Displays menu and gets operation choice
     */
    public static int getOperationChoice() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("        📱 BASIC CALCULATOR");
        System.out.println("=".repeat(40));
        System.out.println("1. ➕  Addition (+)");
        System.out.println("2. ➖  Subtraction (-)");
        System.out.println("3. ✖️  Multiplication (*)");
        System.out.println("4. ➗  Division (/)");
        System.out.println("5. 🔄  Modulo (%)");
        System.out.println("6. 🔋  Power (^)");
        System.out.println("0. 🚪  Exit");
        System.out.println("-".repeat(40));

        while (true) {
            System.out.print("Select operation (0-6): ");
            try {
                int choice = scanner.nextInt();
                if (choice >= 0 && choice <= 6) {
                    return choice;
                } else {
                    System.out.println("❌ Please enter a number between 0 and 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    public static String getOperationSymbol(int choice) {
        return switch (choice) {
            case 1 -> "+";
            case 2 -> "-";
            case 3 -> "×";
            case 4 -> "÷";
            case 5 -> "%";
            case 6 -> "^";
            default -> "?";
        };
    }

    public static String getOperationName(int choice) {
        return switch (choice) {
            case 1 -> "Addition";
            case 2 -> "Subtraction";
            case 3 -> "Multiplication";
            case 4 -> "Division";
            case 5 -> "Modulo";
            case 6 -> "Power";
            default -> "Unknown";
        };
    }

    public static void main(String[] args) {
        System.out.println("🎉 Welcome to the Basic Calculator!");
        System.out.println("Perform arithmetic operations with ease.\n");

        boolean running = true;

        while (running) {
            int choice = getOperationChoice();

            if (choice == 0) {
                running = false;
                System.out.println("\n👋 Thank you for using Basic Calculator. Goodbye!");
                continue;
            }

            // Get operands
            double num1 = getNumberInput("Enter first number: ");
            double num2 = getNumberInput("Enter second number: ");

            // Perform calculation
            double result;
            String operation = getOperationName(choice);
            String symbol = getOperationSymbol(choice);

            try {
                result = switch (choice) {
                    case 1 -> add(num1, num2);
                    case 2 -> subtract(num1, num2);
                    case 3 -> multiply(num1, num2);
                    case 4 -> divide(num1, num2);      // Throws on div by zero
                    case 5 -> modulo(num1, num2);      // Throws on div by zero
                    case 6 -> power(num1, num2);
                    default -> throw new IllegalStateException("Invalid operation");
                };
                // Display result with formatting
                System.out.println("\n" + "─".repeat(40));
                System.out.printf("  %s Operation:%n", operation);
                System.out.printf("  %.4f %s %.4f = %.4f%n", num1, symbol, num2, result);

                // Check for special cases
                if (Double.isInfinite(result)) {
                    System.out.println("  ⚠️  Warning: Result is infinity (overflow)");
                } else if (Double.isNaN(result)) {
                    System.out.println("  ⚠️  Warning: Result is undefined (NaN)");
                } else {
                    // Clean display for whole numbers
                    if (result == Math.floor(result)) {
                        System.out.printf("  Result: %.0f%n", result);
                    } else {
                        System.out.printf("  Result: %.4f%n", result);
                    }
                }
                System.out.println("─".repeat(40));

            } catch (ArithmeticException e) {
                System.out.println("\n" + "❌".repeat(20));
                System.out.println("  ERROR: " + e.getMessage());
                System.out.println("❌".repeat(20));
            }

            // Ask to continue
            System.out.print("\nPerform another calculation? (y/n): ");
            scanner.nextLine(); // Consume newline
            String continueChoice = scanner.nextLine().trim().toLowerCase();
            if (!continueChoice.equals("y") && !continueChoice.equals("yes")) {
                running = false;
                System.out.println("\n👋 Thank you for using Basic Calculator.");
            }

        }

        scanner.close();
    }
}


