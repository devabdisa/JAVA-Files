package BlockAndStstic;

class car{
    car(){
        System.out.println("This constrtactor from car");
    }
}
public class BlockAndStatic {
    BlockAndStatic(){  // block should be inside class not function
        System.out.println("Constructor from BlockAndStatic");
    }
    static{
        System.out.println("This from static");
    }
    {
        System.out.println("This is from Block");
    }
    public static void main(String[] args){
BlockAndStatic br=new BlockAndStatic();
car c=new car();
    }
}
