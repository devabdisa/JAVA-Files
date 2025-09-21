package File;
import java.io.IOException;
import java.io.RandomAccessFile;
public class RandomFile {
    public static void main(String[] args){
        try(
        RandomAccessFile r =new RandomAccessFile("Random.txt", "rws")){
            r.writeUTF("Hello world of ");
            r.writeInt(2025);
            r.writeUTF("Its a great year ");
            r.seek(0);
            
            System.out.println("write is successful");
            String text=r.readUTF();
           int t=r.readInt();
            System.out.println(text);
            System.out.println(t);

            r.close();

        }catch(IOException e){
            System.out.println(e);
        }
        
    }
}
