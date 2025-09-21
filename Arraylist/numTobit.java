package Arraylist;
import java.util.Scanner;
import java.util.ArrayList;


public class numTobit {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number u to convert to bit:1 ");
        int a =s.nextInt();
        ArrayList <Integer> num=new ArrayList<>();
        printnum(num,a);
        System.out.println("Enter a size of 8 bit number: ");
        int b=s.nextInt();
        bitTnum(b);
        s.close();
    }
    public static void  numTbit(ArrayList<Integer> x, int n){
        for(int i=0;i<8;i++){   
         x.add(i,n%2);
         n=n/2;
        }
    }
    public static void printnum(ArrayList<Integer>x , int n){
        numTbit(x,n);
        //System.out.println(x);
        for(int i=0;i<x.size()/2;i++){
            int temp=x.get(i);
            int y=x.get(x.size()-1-i);
            x.set(i,y);
            x.set(x.size()-1-i,temp);
        }
        System.out.println(x);
    }
    public static void bitTnum(int n){
        ArrayList<Integer>x=new ArrayList<>();
        int sum=0;
        for(int i=0;i<8;i++){
            x.add(i,n%10);
            n=n/10;
        }
        //System.out.println(x); it will change its place and .....
        for(int i=0; i<8;i++){
        sum+=(Math.pow(2,i)* x.get(i));
        }
        System.out.println("The bit number"+"("+n+")"+" u gave representes: "+sum);
        
    } 
    public static void printnum(ArrayList<Integer>x ){
        for(int i=0;i<x.size()/2;i++){
            int temp=x.get(i);
            int y=x.get(x.size()-1-i);
            x.set(i,y);
            x.set(x.size()-1-i,temp);
        }
    }
}
