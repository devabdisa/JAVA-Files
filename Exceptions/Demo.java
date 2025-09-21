package Exceptions;
class MyCheckedException extends Exception { // Extends Exception (Checked)
    public MyCheckedException(String message) {
        super(message);
    }
}

public class Demo {
    public static void riskyMethod() throws MyCheckedException {
        throw new MyCheckedException("Checked exception occurred!");
    }

    public static void main(String[] args) {
        // Must handle or declare the exception
        try {
            riskyMethod(); // Compiler forces handling
        } catch (MyCheckedException e) {
            System.out.println("Handled: " + e.getMessage());
        }
    }
}