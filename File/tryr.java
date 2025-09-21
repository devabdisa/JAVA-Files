package File;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class tryr {
    public static void main(String[] args) {
        try(
        FileWriter fr=new FileWriter("filer.txt");
                BufferedReader br =new BufferedReader(new FileReader("filer.txt"));
        BufferedWriter bw=new BufferedWriter(fr)){
            String text ="Hi this is the first line";
            String text1 ="Hi this is the second line";
            String text2 ="Hi this is the third line";
            String text3 ="Hi this is the fourth line";
            bw.write(text);
            bw.newLine();
            bw.write(text1);
            bw.newLine();
            bw.write(text2);
            bw.newLine();
            bw.write(text3);
            bw.newLine();
            bw.close();
            System.out.println("Written succesfully");
        String line;
        while((line=br.readLine())!=null){
            System.out.println(line);
        } 
        br.close();
        System.out.println("Read successful");
        }catch(IOException e){
            e.printStackTrace();
        }
        try(FileOutputStream fwt= new FileOutputStream("Filerr.txt")){
            String text="Hello niggas";
            int i=10;
            fwt.write(text.getBytes());
            //fwt.write(i);
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
