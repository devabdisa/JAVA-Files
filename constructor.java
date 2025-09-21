import java.util.Scanner;
public class constructor {
   
        private int length;
        private int width;
        public constructor(){ // explicit constructor invocation.
            this(20,20);
            System.out.println("EX... IS CALLED");
        }
        public constructor(int x, int y){
            this.length=x;
            this.width=y;
            System.out.println("Parametrized");
        }
       /*  public constructor(){
            length=1;
            width=1;
        }*/
        constructor(constructor p){
            this.length=p.length;
            this.width=p.width;
        }
        public void setRectangle(){
            Scanner sc=new Scanner(System.in); 
            int y=sc.nextInt();
            int z=sc.nextInt();
            length=y;
            width=z;
            sc.close();
        }
        
        public void display(){
            System.out.println("length "+length+"  width "+width);
        }
        public class hello extends constructor {
            public hello() {
                super(10, 10);
                // Add any specific implementation or leave it empty
            }
            void setRE(){
            super.setRectangle();
            }
        }
    
        public static void main(String[] args){
         /*  constructor Rec=new constructor();
            Rec.display();
            Rec.setRectangle();
            Rec.display();
            constructor R=new constructor(5,6);
            R.display();
            constructor R1=new constructor(Rec);
            R1.display();
            constructor C=new constructor();
            C.length=10;
             */
            constructor outer = new constructor();
            hello h = outer.new hello();
            h.display();
            h.setRectangle();
        }
    static{
        System.out.println("Static is printed ");
    }
    {
        System.out.println("instance block is printed ");
    }
}
