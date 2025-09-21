package labExam;
import java.io.*;

public class tryw {
    static void addstudent(int id, String name){
        try(RandomAccessFile raf = new RandomAccessFile("Rrandom.dat", "rw")) {
            raf.seek(raf.length());
            raf.writeInt(id);
            raf.writeUTF(name);
            System.out.println("Added: " + id + " Name: " + name);
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    static void readStudent(){
        try(RandomAccessFile raf = new RandomAccessFile("Rrandom.dat", "r")) {
            raf.seek(0);
            while(raf.getFilePointer() < raf.length()){
                int id = raf.readInt();
                String name = raf.readUTF();
                if(id != -1)
                    System.out.println("Name: " + name + " Id: " + id);
            }
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    static void searchById(int targetId) {
        try(RandomAccessFile raf = new RandomAccessFile("Rrandom.dat", "r")) {
            raf.seek(0);
            boolean found = false;
            while(raf.getFilePointer() < raf.length()){
                int id = raf.readInt();
                String name = raf.readUTF();
                if(id == targetId){
                    System.out.println("Student with Id: " + id + " Name: " + name);
                    found = true;
                    break;
                }
            }
            if(!found) {
                System.out.println("Student with Id: " + targetId + " not found.");
            }
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        addstudent(1,"Abdi");
        addstudent(2,"Tadess");
        addstudent(3,"begna");
        addstudent(4,"aboma");
        addstudent(5,"keshebaye");
        System.out.println("\nAll Students:");
        readStudent();
        System.out.println("\nSearch for Id 3:");
        searchById(3);
    }
}







/*package labExam;
import java.io.*;
public class tryw {
    static void addstudent(int id, String name){
        try(RandomAccessFile raf= new RandomAccessFile("Rrandom.dat","rw")){
            raf.seek(raf.length());
            raf.writeInt(id);
            raf.writeUTF(name);
            System.out.println("Added: "+id + "Name:" +name );
        }
    }
    static void readStudent(){
        try(RandomAccessFile raf=new RandomAccessFile("Rrandom.dat","r")){
        raf.seek(0);
        while(raf.getFilePointer() < raf.length()){
            int id=raf.readInt();
            String name=raf.readUTF();
            if(id!=-1)
            System.out.println("Name "+name+"Id:" +id);
        }
        }
    }
    static void searchById(int targetId) throws IOException{
        try(RandomAccessFile raf=new RandomAccessFile("Rrandom.dat","rw")){
            raf.seek(0);
            while(raf.getFilePointer()<raf.length()){
                int id=raf.readInt();
                String name=raf.readUTF();
                if(id==targetId){
                    System.out.println("Student with Id: "+id+"Name: "+name);
                }
            }
        }
    }
    public static void main(String[] args){
        addStudent(1,"Abdi");
        addStudent(2,"Tadess");
        addStudent(3,"begna");
        addStudent(4,"aboma");
        addStudent(5,"keshebaye");
        readAllStudents();

    }
}
*/