package Arraylist;
import java.util.ArrayList;
public class arrayList {
    public static void main(String[] args){
        ArrayList <Integer> x=new ArrayList<>();
        x.add(0,1);
        x.add(1,2);
        x.add(2,3);
        x.add(3,4);
        x.add(4,5);
System.out.println(x); // [1,2,3,4,5]
System.out.println(x.get(2)); // 3

    }
}
