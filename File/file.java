package File;
import java.io.*;
public class file {
    public static void main(String[] args) {
        String text="Hello, this is first line";
        String text1="Hello, this is second line";
        String text2="Hello, this is second line";
        String text3="Hello, this is second line";

        try{
        File myfile=new File("FILE.txt");
        if(myfile.createNewFile())
        System.out.println("File "+myfile.getName()+" created Successfully");
        else
        System.out.println("File already created");
        FileOutputStream writer=new FileOutputStream("FILE.txt");
        writer.write((text+"\n").getBytes());
        writer.write((text1+"\n").getBytes());
        writer.write((text2+"\n").getBytes());
        writer.write((text3+"\n").getBytes());

        writer.close();
        System.out.println("File written successfully");
        FileInputStream reader =new FileInputStream("FILE.txt");
            int i;
            while((i=reader.read())!=-1){
                System.out.print((char)i);
            }
            reader.close();
            System.out.println("File read successfully");
        }catch(Exception e){
            e.printStackTrace();
        }
        
        
    }
}
