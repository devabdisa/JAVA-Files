public class overidden {
    // Superclass
class Animal {
    void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

// Subclass
class Dog extends Animal {
    @Override
    void makeSound() {
        super.makeSound();
        System.out.println("Woof! Woof!");
    }
}

    public static void main(String[] args) {
       //Animal myAnimal;
      // myAnimal = new Dog();  // Polymorphic behavior
        //myAnimal.makeSound();         // Output: "Woof! Woof!"
        Shape myShape;  // Reference to superclass

        // Create a Circle object
        myShape = new Circle();
        myShape.draw();  // Output: "Drawing a circle"

        // Create a Rectangle object
        myShape = new Rectangle();
        myShape.draw();  // Output: "Drawing a rectangle"
    }
}
// Superclass
class Shape {
    void draw() {
        System.out.println("Drawing a generic shape");
    }
}

// Subclass
class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a circle");
    }
}

// Subclass
class Rectangle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a rectangle");
    }
}
  