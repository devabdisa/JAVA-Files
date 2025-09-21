package Exceptions;
import java.io.IOException;

class examplePPt3 {

    // Method that throws an IOException
    void triggerException() throws IOException {
        throw new IOException("Device error"); // Checked exception
    }

    // Method that propagates the exception
    void propagateException() throws IOException {
        System.out.println("Propagate Exception");
        triggerException();
        System.out.println("Propagate Exception");// this wont excute
    }

    // Method that handles the exception
    void handleException() {
        try {
            propagateException();
        } catch (Exception e) {
            System.out.println("Exception handled: " + e.getMessage());
            // e=Exception handled: java.io.IOException: Device error   e.getMessage()=Exception handled: Device Error
        }
    }

    // Main method to test the flow
    public static void main(String[] args) {
        examplePPt3 obj = new examplePPt3();
        try{
        obj.triggerException();
        }catch(Exception e){
            System.out.println(e);
        }
        obj.handleException();
        System.out.println("Normal flow continues...");
    }
}

