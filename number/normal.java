package number;

import java.util.Scanner;

public class normal {
    public static void main(String arg[]){
    Scanner s=new Scanner(System.in);
    System.out.println("Enter a number");
    int x=s.nextInt();
    int[] ar= new int[16];
    int n=1;
    int t=16;
    for(int i=0 ;i<t; i++){
        ar[i]=(x/n)%10;
        n=n*10;
    }
    for(int i=0; i<16; i++){
        System.out.print(ar[i]+", ");
       }
       s.close();
}
}