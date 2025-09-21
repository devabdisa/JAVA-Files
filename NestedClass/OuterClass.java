package NestedClass;

public class OuterClass {
    String s="HIII";
    static double t=14.5;
    void println(){
        System.out.println("Form outer class ");
    }
    static public class STAT{
        int x=10;
        int y=20;
        void display(){
         //   System.out.println(s);  its error 
         System.out.println("From static nested class");
            System.out.println(t);
        }

    }
     class Inner{
        String y="name";
        void print(){
         System.out.println(s);
         System.out.println(t);
         System.out.println("From non static nested class");
         OuterClass.this.println();
        }
    }
    public static void main(String[] args){
        OuterClass.STAT st=new OuterClass.STAT();
        st.display();
        OuterClass o=new OuterClass();
        OuterClass.Inner in=o.new Inner();
        in.print();
    }
}
