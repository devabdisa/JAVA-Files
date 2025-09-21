package Exceptions;

public class tryAndCatchNested {
    public static void main(String[] args){
        try{
            //  so when there is An exception it totaly go to the catch not nested try
            int b[]={1,2};
            System.out.println(b[4]);
            try{
                System.out.println("HI forom inside try");
                int a=10/0;
                System.out.println(a);
            }catch(ArithmeticException e){
                System.out.println("HI from inside catch");
                System.out.println(e.getMessage());
            }
        }catch(ArrayIndexOutOfBoundsException f){
            System.out.println("HI from outside catch");
            System.out.println(f);
        }
    }
}
