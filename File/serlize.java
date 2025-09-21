package File;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class serlize {
    
    public static void main(String[] args){
        student s1=new student();
        s1.name="Abdi";
        s1.id=10;
        s1.gpa=3.5;
        try(
        ObjectOutputStream or=new ObjectOutputStream(new FileOutputStream("Serlize.txt"));
        ObjectInputStream in =new ObjectInputStream(new FileInputStream("Serlize.txt"))){
            /*FileOutputStream r =new FileOutputStream("Serlize.txt")
               ObjectOutputStream or=new ObjectOutputStream(r);
            */

        or.writeObject(s1);
        or.close();
        System.out.println("Object written successfully");
        student s2=(student) in.readObject();
            System.out.println("Student info");
            s2.display();
            in.close();
        }catch(IOException |ClassNotFoundException e){
            System.out.println(e);
        }
    }
}
