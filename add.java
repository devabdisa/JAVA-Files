import java.util.Scanner; 
public class add {
    public static void main(String[] arg){
    Scanner operation =new Scanner(System.in);
    System.out.print("Enter two numbers: ");
    float x=operation.nextFloat(); 
    float y=operation.nextFloat();
    int sum=(int )x+(int)y;
    System.out.println("The sum of "+x+" and "+y+ " is: "+sum);
    System.out.println("The differnce of "+x+" and "+y+ " is: "+(x-y));
    System.out.println("the product of "+x+" and "+y+" is: "+(x*y));
    System.out.println("The division of "+x+" and "+y+ " is: "+(x/y));  
    operation.close();
    }
    public static void div(){
        int x=10;
        int y=2;
        System.out.println("The division of "+x+" and "+y+ " is: "+(x/y));  
 
    }
}
