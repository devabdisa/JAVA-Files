public class TypeCasting {
    public static void main(String[] arg){
    int x=10; 
    double y;
    y=x;
    System.out.println("The value of x after typecasting is: "+x);
    System.out.println("The value of y after typecasting is: "+y);
    double z=9.4;  
    x=(int)z;
    //    x=(double)z; its error 
    byte t;
    t=(byte)x;
    System.out.println("The value of t after typecasting is: "+t);
    System.out.println("The value of x after typecasting is: "+x);
    System.out.println(Float.MIN_VALUE);
    }
}
