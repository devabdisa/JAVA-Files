package labExam;

public class blockAndStatic {
    static{
        System.out.println("HEllo from static");
    }
    {
        System.out.println("Hello from block");
    }
    void display(){
        System.out.println("MY G");
    }
    public static void main(String[] arg){
        blockAndStatic x=new blockAndStatic();
        blockAndStatic y=new blockAndStatic();
        blockAndStatic z=new blockAndStatic();

        x.display();
        y.display();
        z.display();
    }
}
