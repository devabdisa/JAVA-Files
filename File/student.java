package File;

public class student implements java.io.Serializable {
   String name;
   int id;
   double gpa; 
   public void display(){
    System.out.println("Name :"+name);
    System.out.println("Id :"+id);
    System.out.println("Gpa :"+gpa);

   }
}
