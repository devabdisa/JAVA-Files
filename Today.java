
import java.util.Scanner;

public class Today {
    public static void main(String[] args) {
        System.out.println("Hello, Java!!");

        int x, y, z;
        Scanner tr = new Scanner(System.in);

        System.out.print("Enter the first integer: ");
        x = tr.nextInt();

        System.out.print("Enter the second integer: ");
        y = tr.nextInt();

        System.out.print("Enter the third integer: ");
        z = tr.nextInt();

        int sum = x + y + z;
        System.out.println("The sum of the numbers is: " + sum);
        tr.close();
    }
}
    