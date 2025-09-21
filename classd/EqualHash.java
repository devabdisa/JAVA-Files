package classd;

public class EqualHash {
    int i;
    String s;
    EqualHash (){
        this.i=10;
        this.s="Hi";
    }
    void setInf(int i,String s){
        this.i=i;
        this.s=s;
    }
    void display(){
        System.out.println("Integer: "+i+"String: "+s);
    }
    public static void main(String[] args){
        EqualHash s= new EqualHash();
        EqualHash t= new EqualHash();
        t.setInf(10, "Hi");
        System.out.println(s.equals(t));
        System.out.println(s.hashCode());
        System.out.println(t.hashCode());

    }
}
