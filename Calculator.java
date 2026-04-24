import java.util.Scanner;

/**
 * A simple calculator application that performs basic arithmetic operations.
 */
public class Calculator {
    
    /**
     * Adds two numbers.
     * @param a the first number
     * @param b the second number
     * @return the sum of a and b
     */
    public static double add(double a, double b) {
        return a + b;
    }
    
    /**
     * Subtracts two numbers.
     * @param a the first number
     * @param b the second number to subtract
     * @return the difference of a and b
     */
    public static double subtract(double a, double b) {
        return a - b;
    }
    
    /**
     * Multiplies two numbers.
     * @param a the first number
     * @param b the second number
     * @return the product of a and b
     */
    public static double multiply(double a, double b) {
        return a * b;
    }
    
    /**
     * Divides two numbers.
     * @param a the dividend
     * @param b the divisor
     * @return the quotient of a divided by b
     * @throws IllegalArgumentException if b is zero
     */
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }
    
    /**
     * Calculates the remainder of division.
     * @param a the dividend
     * @param b the divisor
     * @return the remainder of a divided by b
     * @throws IllegalArgumentException if b is zero
     */
    public static double modulo(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a % b;
    }
    
    /**
     * Main method - entry point for the calculator application.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalculating = true;
        
        System.out.println("=== Simple Calculator ===");
        System.out.println("Operations: +, -, *, /, %");
        System.out.println("Type 'exit' to quit\n");
        
        while (continueCalculating) {
            try {
                System.out.print("Enter first number: ");
                if (!scanner.hasNextDouble()) {
                    String input = scanner.nextLine();
                    if (input.equalsIgnoreCase("exit")) {
                        continueCalculating = false;
                        System.out.println("Thank you for using the Calculator!");
                        break;
                    }
                    System.out.println("Invalid input. Please enter a valid number.");
                    continue;
                }
                double firstNumber = scanner.nextDouble();
                
                System.out.print("Enter operator (+, -, *, /, %): ");
                String operator = scanner.next();
                
                System.out.print("Enter second number: ");
                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input. Please enter a valid number.");
                    scanner.nextLine();
                    continue;
                }
                double secondNumber = scanner.nextDouble();
                
                double result;
                
                switch (operator) {
                    case "+":
                        result = add(firstNumber, secondNumber);
                        System.out.printf("Result: %.2f + %.2f = %.2f\n\n", firstNumber, secondNumber, result);
                        break;
                    case "-":
                        result = subtract(firstNumber, secondNumber);
                        System.out.printf("Result: %.2f - %.2f = %.2f\n\n", firstNumber, secondNumber, result);
                        break;
                    case "*":
                        result = multiply(firstNumber, secondNumber);
                        System.out.printf("Result: %.2f * %.2f = %.2f\n\n", firstNumber, secondNumber, result);
                        break;
                    case "/":
                        result = divide(firstNumber, secondNumber);
                        System.out.printf("Result: %.2f / %.2f = %.2f\n\n", firstNumber, secondNumber, result);
                        break;
                    case "%":
                        result = modulo(firstNumber, secondNumber);
                        System.out.printf("Result: %.2f %% %.2f = %.2f\n\n", firstNumber, secondNumber, result);
                        break;
                    default:
                        System.out.println("Invalid operator. Please use +, -, *, /, or %\n");
                }
                
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
}
