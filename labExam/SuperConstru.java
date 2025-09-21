package labExam;
class animal{
    String name="Animal";
    animal(){
        System.out.println("defualt Animal constructor called ");
    }
    animal(String name){
        this.name=name;
        System.out.println("parametrized Animal constructor called");
    }
    animal(animal a){
        this.name=a.name;
        System.out.println("Copy Animal constructor called ");
    }
    void display(){
        System.out.println("this is "+name);
    }
}
class Dog extends animal{
    String name="Dog";
    Dog(){
        System.out.println("defualt Dog constructor called ");
    }
    Dog(String name){
        super(name);
        this.name=name;
        System.out.println("Parametrized dog constructor called");
    }
    Dog(Dog d){
        super(d);
        this.name=d.name;
    }
    @Override
    void display(){
        System.out.println("Parent: "+super.name);
        System.out.println("Child: "+ name);
    }
}
public class SuperConstru {
    public static void main(String[] args){
        Dog dog =new Dog();
        dog.display();
        Dog dog1=new Dog("Pitbull");
        dog1.display();
        Dog dog2=new Dog(dog1);
        dog2.display();

    }
}
