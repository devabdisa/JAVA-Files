class shape{
    int d1;
    int d2;
    shape(int d1, int d2){
        this.d1=d1;
        this.d2=d2;
    }
    double area(){
        System.out.println("Area inside shape is undefined ");
        return 0;
    }
    void name(){
        System.out.println("Hello from shape");
    }
}
class rectangle extends shape{
    rectangle(int a,int b){
        super(a,b);
    }
    double area(){
        System.out.println("Inside rectangle shape");
        return d1*d2;
    }
    void name(){
        System.out.println("Hello from rectngle");
    }
}
class square extends rectangle{
    square(int a,int b){
        super(a,b);   
    }
    double area(){
        System.out.println("Inside Square shape");
        return d1*d2;
    }
}
class trinagle extends shape{
    trinagle(int c ,int d){
        super(c,d);
    }
    double area(){
        System.out.println("Inside triangle shape");
        return d1*d2;
    }
}


public class inheritanPOLY {
    public static void main(String[] args){
        shape s=new shape(2,3);
        rectangle r= new rectangle(3, 4);
        trinagle t=new trinagle(4, 5);
        square squ=new square(10,10);
        shape figreg;
        r=squ;   // rectangle rec;   rec=squ is also possible 
        System.out.println("Area :"+r.area());
        figreg=r; // this figreg is refering to square not to rectangle 
        System.out.println("Area :"+figreg.area());
        figreg=t;
        System.out.println("Area :"+figreg.area());
        figreg=s;
        System.out.println("Area :"+figreg.area());
        squ.name();

    }
}
