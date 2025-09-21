package Stati;
import java.util.Scanner;
public class STATi {
    class INFO
    {
        String name;
        int age;
        public INFO(){}
        public INFO (String Name, int Age){
            name=Name; 
            age=Age;
        }
        public void setAge(int Age){
            age=Age;
        }
        public void setName(String Name ){
            name=Name;
        }
        public void displayInfo(){
            System.out.println("The name of the user: "+name);
            System.out.println(" The age of the user: "+age);
        } 
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name of the user");
        String n=sc.nextLine();
        System.out.println("Enter the age of the user");
        int a=sc.nextInt();
        STATi s=new STATi();
        INFO user=s.new INFO("Unknown",0);
        user.displayInfo(); 
        INFO user1=s.new INFO();
         user1.setName(n);;
         user1.setAge(a);
        user1.displayInfo();
         sc.close();
    } 
}
