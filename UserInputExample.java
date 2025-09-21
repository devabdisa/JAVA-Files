import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class UserInputExample {
    public static void main(String[] args) {
        // Create a BufferedReader using InputStreamReader
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        try {
            // Prompt the user for input
            System.out.print("Enter your name: ");
            String name = reader.readLine(); // Read a line of text

            System.out.print("Enter your age: ");
            String ageStr = reader.readLine(); // Read a line of text
            int age = Integer.parseInt(ageStr); // Convert string to integer

            System.out.print("Enter your height in meters: ");
            String heightStr = reader.readLine(); // Read a line of text
            double height = Double.parseDouble(heightStr); // Convert string to double

            // Display the input back to the user
            System.out.println("Hello, " + name + "!");
            System.out.println("You are " + age + " years old.");
            System.out.println("Your height is " + height + " meters.");
        } catch (IOException e) {
            e.printStackTrace(); // Handle IOException
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        } finally {
            try {
                // Close the BufferedReader
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
    

