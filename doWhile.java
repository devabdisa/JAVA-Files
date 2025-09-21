import java.util.Scanner;
public class doWhile {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int count=0;
        int n;
        /*do{
            do{
            System.out.print("Enter a number between 1 and 10  ");
            n=s.nextInt();
            }while(n<0||n>10);
            count++;
        }while(count<=4);
        s.close();
        */
        // code for adding 10 odd numbers  
        count=0;
        int sum=0;
        do{
            do{
                System.out.print("Enter odd number :");
                n=s.nextInt();
            }while(n%2==0);
            sum+=n;
            count++;
        }while(count<2);
        System.out.println("The sum of the odd numbers is :"+sum);
        s.close();

    }
}
