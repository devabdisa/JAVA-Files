package Stati;
import java.util.Scanner;
class Car {
    // Instance variable
     String brand;

    // Constructor to initialize the brand
    public Car(String brand) {
        this.brand = brand;
    }

    // Instance method (not static, requires an object)
    public void displayBrand() {
        System.out.println("The car brand is: " + brand);
    }
}

public class NoStatic {
    public static void main(String[] args) {
        // Create an object of the Car class
        Car myCar = new Car("Toyota");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the brand of the car");
        String n=sc.nextLine();
        Car Mycar =new Car(n);
        Mycar.displayBrand();
        // Call the instance method using the object
        myCar.displayBrand();
        sc.close();
    }
}
