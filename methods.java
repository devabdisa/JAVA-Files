import java.util.Scanner;
public class methods {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        int x= s.nextInt();
        printFibonacci(x);
        System.out.println();
        System.out.println("Enter two numbers that u want to print even numbers between them: ");
        int a= s.nextInt();
        int b= s.nextInt();
        even(a,b);
        s.close();
    }
    public static int fibonacci(int a){
        if(a<=1){
            return a;
        }
        return fibonacci(a-1)+fibonacci(a-2);
    }
    public static void printFibonacci(int n){
        for(int i=0; i<=n; i++){
            System.out.print(fibonacci(i)+", ");
        }
    }
    public static void even(int x ,int y){
        for(int i=x; i<=y; i++){
            if(i%2==0){
                System.out.print(i+", ");
            }
        }
    }
}
