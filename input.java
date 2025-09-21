import java.util.Scanner;
public class input {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for input
        System.out.print("Enter your name: ");
        String name = scanner.nextLine(); // Read a string input

        System.out.print("Enter your age: ");
        int age = scanner.nextInt(); // Read an integer input

        System.out.print("Enter your height in meters: ");
        double height = scanner.nextDouble(); // Read a double input

        // Display the input back to the user
        System.out.println("Hello, " + name + "!");
        System.out.println("You are " + age + " years old.");
        System.out.println("Your height is " + height + " meters.");
        System.out.println("Enter a charachter");
        char x=scanner.next().charAt(0); 
        System.out.println(x);   
        // Close the scanner
        scanner.close();
    }

}
