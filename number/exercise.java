package number;
import java.util.Scanner;
public class exercise {
    public static void main(String arg[]){
    Scanner s=new Scanner(System.in);
    System.out.println("Enter any for digit number");
    int x=s.nextInt();
    int [] ar= new int[4];
    ar[3]=x%10;
    ar[2]=(x/10)%10;
    ar[1]=(x/100)%10;
    ar[0]=(x/1000)%10;
   for(int i=0; i<4; i++){
    System.out.print(ar[i]+", ");
   }
   s.close();
    }
}
