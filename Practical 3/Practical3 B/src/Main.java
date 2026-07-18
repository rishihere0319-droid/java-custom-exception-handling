// Define a custom exception class by extending the built-in Exception class
class CustomException extends Exception {
    public CustomException(String message) {
        super(message);
    }
}

class ExceptionDemo {
    // Method to validate input value using Guard Clauses (removing redundant 'else' blocks)
    public void performTask(final int value) throws CustomException {
        // Check if the value is negative
        if (value < 0) {
            throw new CustomException("Value cannot be negative");
        } 
        
        // Check if the value exceeds the maximum limit
        if (value > 100) {
            throw new CustomException("Value cannot exceed 100");
        } 
        
        // Executes only if the value passes both validation checks
        System.out.println("Task performed successfully");
    }
}

public class Main {
    public static void main(String[] args) {
        final ExceptionDemo demo = new ExceptionDemo();

        try {
            demo.performTask(50);   // Valid value: This will execute successfully
            demo.performTask(-10);  // Invalid value: Throws exception and jumps straight to the catch block
            demo.performTask(120);  // Unreachable code: This line will not execute because of the previous error
        } catch (CustomException e) {
            // Handles the custom exception and prints the targeted error message
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }
    }
}