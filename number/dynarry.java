package number;

import java.util.ArrayList;
import java.util.Scanner;

public class dynarry {
    public static void main(String arg[]) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a bit number");
        String input = s.nextLine(); // Read the input as a string

        ArrayList<Integer> ar = new ArrayList<>(input.length()); // Dynamic array with initial capacity of input length

        // Process each character of the string
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isDigit(c)) {
                ar.add(Character.getNumericValue(c)); // Add each digit to the ArrayList
            }
        }

        System.out.println("The digits you entered are:");
        for (int i = 0; i < ar.size(); i++) {
            System.out.print(ar.get(i) + ", "); // Access elements using the get method
        }

        s.close();
    }
}