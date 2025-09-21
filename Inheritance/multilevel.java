//package Inheritance;
// Grandparent class (Level 1)
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Parent class (Level 2)
class Mammal extends Animal {
    void walk() {
        System.out.println("This mammal can walk.");
    }
    String n="Abdi";
  /*  void eat(){
        System.out.println("Mammal can eat");
    }
        */
}

// Child class (Level 3)
class Dog extends Mammal {
    void bark() {
        System.out.println("This dog barks.");
    }
    void walk(){
        System.out.println("The dog is walking");
     //   super.eat();
    }
    void eat(){
        System.out.println("Dog is eating ");
    }
    void display(){
        String n="Gelan";
        System.out.println(n);
        System.out.println(super.n);

    }
}


public class multilevel {
    public static void main(String[] args) {
        Animal ani=new Mammal();
        ani.eat();
        Dog dog = new Dog();

        // Dog class methods
        dog.bark();

        // Mammal class methods
        dog.walk();

        // Animal class methods
        dog.eat();
        dog.display();
        System.out.println(new Animal());
    }
}
