public class TT{
    static int i=0;
    int j=0;
    TT(){
     i=i+2;
     j=i++;
    }
    public static void main(String[] args){
     TT t=new TT();
     TT t1=new TT();
     System.out.println(t.i+" "+t.j);   
     System.out.println(t1.i+" "+t1.j);   
     String text="Java is programming language";
     System.out.println(text.getBytes());
     
     //String j;
       // j=(String)k[];

    }
}