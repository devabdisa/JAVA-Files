package File;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.IOException;
public class unserlize {
    public static void main(String[] args){
        try(
        ObjectInputStream in=new ObjectInputStream(new FileInputStream("serlize.txt"))){
        student s3=new student();
        s3=(student) in.readObject();
        System.out.println("Displaying student info");
        s3.display();
        }catch(IOException e){
            System.out.println(e);

        }catch(ClassNotFoundException f){
            System.out.println(f);
        }

    }
}
