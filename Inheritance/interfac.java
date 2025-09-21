interface Animal{
    public int i=10;
   public void walk();
    public void eat();
}
class Dog implements Animal{

  public void walk(){
 System.out.println("dogs can walk"+i);
  }
  public void eat(){
System.out.println("dog eats meat");
  }
}
public class interfac {
    public static void main(String[] args) {
        Animal A=new Dog();
        A.walk();
        
    }
}
