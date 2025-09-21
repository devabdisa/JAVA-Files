package Exceptions;
import java.lang.ArithmeticException;
import java.lang.ArrayIndexOutOfBoundsException;

public class tryAndCatch {
    public static void main(String[] args ){
        try{
            int a=50/0;
            System.out.println(a);
            int b[]={1,2,3,4};
            System.out.println(b[9]);
            System.out.println("ghhgh");  // this code is not going to be excuted
        }catch(ArithmeticException e){
            System.out.println(e);
        }
      //  System.out.println("Hii");  code should not exist between catch or catch and try   but it  is possible for nested try{} 
        catch(ArrayIndexOutOfBoundsException c){
            System.out.println(c);
        }
        finally{
            System.out.println("HII");
          /*  int y=50/0;
            System.out.println(y);*/   // exceptions must be handled or the rest of the code will not excuted 
            System.out.println("by");
        }
    }
}
