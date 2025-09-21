package File;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class Buffer {
    public static void main(String[] args){
        String filename="Bufferfile.txt";
        try(
            BufferedWriter bw=new BufferedWriter(new FileWriter(filename));
            BufferedReader br =new BufferedReader(new FileReader(filename))){
                bw.write("HI first line \n");
                bw.write("second line\n");
                bw.write("third lin\ne");
                bw.write("fourth line\n");
                bw.close();
                System.out.println("File is written successfully");

        }catch(Exception e){
            System.out.println(e);
        }
        String line;
        try(BufferedWriter Nbw=new BufferedWriter(new FileWriter("BFILE.txt"));
        BufferedReader Nbr =new BufferedReader(new FileReader(filename))){
            while((line=Nbr.readLine())!=null){
                Nbw.write(line);
                Nbw.newLine();
            }
        }catch(Exception f){
            System.out.println(f);

        }
    }    
}
