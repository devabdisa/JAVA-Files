package Exceptions;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class checked {
     void readFile(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        System.out.println(reader.readLine());
        reader.close();
    }

    public static void main(String[] args) {
        checked example = new checked();

        try {
            example.readFile("nonexistent.txt"); // Attempt to read a missing file
        } catch (IOException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }

}
