package File;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
public class ReadBytes {
    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("filedata.txt")){
            int ch;
            while ((ch = fis.read()) != -1) {
                System.out.print((char) ch);
            }
            System.out.println("Read Successsfully");
        } catch (IOException e) {
            System.out.println(e);
            e.printStackTrace();// give us the detail info about the exception
        }
        try (FileOutputStream fos = new FileOutputStream("filedata.txt")) {
            String content = "Hello Byte Stream!";
            fos.write(content.getBytes());
            System.out.println("Written successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
            try (FileOutputStream f = new FileOutputStream("filedata1.bat")) {
                byte[] binaryData = {0x48, 0x65, 0x6C, 0x6C, 0x6F}; // Binary data for "Hello"
                f.write(binaryData);
                System.out.println("Binary data written successfully.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    

    
}

