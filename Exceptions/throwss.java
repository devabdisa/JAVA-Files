package Exceptions;

import java.io.IOException;

public class throwss {
    static void Thhrow() throws ArithmeticException{
        throw new ArithmeticException("JUST trying no error");
    }
    static void  che()throws IOException{
        throw new IOException("Throwing IOexception");
    }
    static void propa(){
        Thhrow();
        throw new ArithmeticException();
        //che(); this will produce compile time error 
    }
    public static void main(String[] args) {
        Thhrow();

    }
}