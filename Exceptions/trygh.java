package Exceptions;
public class trygh {
    public static void main(String[] args) {
      try{
        System.out.println("HII");
          System.out.println("Hello"+" "+1/0);
      }catch(ArrayIndexOutOfBoundsException e){
         System.out.println("World");
    }finally{
      System.out.println("kkkkk");
    }
    System.out.println("HJJJJJ");
}
}
