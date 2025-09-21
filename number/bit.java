package number;

import java.util.ArrayList;
import java.util.Scanner;

public class bit {
    public static void main(String arg[]) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number");
        int input = s.nextInt(); // Read the input as an integer

        ArrayList<Integer> ar = new ArrayList<>(); // Dynamic array to store bits

        // Convert the number to binary and store each bit in the ArrayList
        while (input > 0) {
            ar.add(input % 2); // Add the least significant bit to the ArrayList
            input = input / 2; // Divide the number by 2 to get the next bit
        }

        // Since the bits are added in reverse order, reverse the ArrayList
        ArrayList<Integer> reversedAr = new ArrayList<>();
        for (int i = ar.size() - 1; i >= 0; i--) {
            reversedAr.add(ar.get(i));
        }

        System.out.println("The bits of the number are:");
        for (int i = 0; i < reversedAr.size(); i++) {
            System.out.print(reversedAr.get(i) + " "); // Access elements using the get method
        }

        s.close();
    }
}
