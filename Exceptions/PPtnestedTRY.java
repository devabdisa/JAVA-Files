package Exceptions;

public class PPtnestedTRY {
    public static void main(String[] args) {
        try {
            // Outer try block
            int[] numbers = {1, 2, 3};
            System.out.println("Accessing element at index 3: ");
            try {
                // Inner try block
                int result = numbers[3]; // This may throw ArrayIndexOutOfBoundsException
                System.out.println("Element at index 3: " + result);
            } catch (ArrayIndexOutOfBoundsException e) {
                // Inner catch block
                System.out.println("An ArrayIndexOutOfBoundsException occurred: " + e.getMessage());    }
           System.out.println("Inner try-catch block executed successfully.");
        } catch (Exception e) {
            // Outer catch block
            System.out.println("An exception occurred in the outer try block: " + e.getMessage());
        } finally {
            // Finally block
            System.out.println("Finally block executed.");   }
        System.out.println("Program execution continues after the nested try-catch block.");
    }
}
