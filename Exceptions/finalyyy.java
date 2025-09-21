package Exceptions;

class FinallyDemo {
    
    // Throws an exception out of the method
    static void procA() {
        try {
            System.out.println("Inside procA");
            throw new RuntimeException("Demo");
        } finally {
            System.out.println("procA's finally block executed");
        }
    }

    // Returns from within a try block
    static void procB() {
      //  procA();
        try {
            System.out.println("Inside procB");
            return;
        } finally {
            System.out.println("procB's finally block executed");
        }
    }

    // Executes a try block normally
    static void procC() {
        try {
            System.out.println("Inside procC");
        } finally {
            System.out.println("procC's finally block executed");
        }
    }

    public static void main(String[] args) {
        try {
            procA();
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
        
        procB();
        procC();
    }
}
