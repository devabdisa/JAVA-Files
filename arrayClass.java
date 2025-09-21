import java.util.Scanner;
import java.util.Arrays;
public class arrayClass{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n=input.nextInt();
        int[] arr=new int[n];
        fillArray(arr, n);
        for(int i=0; i<n; i++)
        System.out.print(arr[i]+" ");
        System.out.println();
/*
 * 
 * 
 * 
 * 
 * 
                                                                                  */ 
        int[] x = {5,3,4,56,43,4,578,54,78,8,89,2,1,56,23,40,90,100};
        for(int i=0;i<x.length;i++){
            System.out.print(x[i]+" ");
        }
        Arrays.sort(x);
        System.out.println();
        for(int i=0; i<x.length;i++)
        System.out.print(x[i]+" ");
        input.close();
        
    }



    public static void fillArray(int[] x, int a){
    Scanner s=new Scanner(System.in);
    System.out.println("Enter elements of array");
        for(int i=0; i<a; i++){
            x[i]=s.nextInt();
        }
        s.close();
    }
}