package Exceptions;
public class Throw {
    static void display(int age){
        if(age<0)
        throw new ArithmeticException("age must be non negative number");
        else
        System.out.println("Legal to vote");

    }
    static void arr(){
        int a[]={1,2,3,4};
        System.out.println(a[10]);
    }
    public static void main(String[] args){
       try{
    display(-1);
    }catch(Exception e){
        System.out.println(e.getMessage());
    }
        System.out.println("hi");
     arr();
    
}
}