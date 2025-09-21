package Arraylist;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

class rectangle{
    int l;
    int w;
    rectangle(){
        this.l=10;
        this.w=12;
    }
    rectangle(int l,int w){
        this.l=l;
        this.w=w;
    }
    int getArea(){
        return l*w;
    }
}
class square extends rectangle{
    void info(){
        l=10;
    }
}
public class oarray {
    public static void main(String[] args){
        rectangle[] r=new rectangle[1];
    //    System.out.println("Area: "+ r[0].getArea());   thisis error becuase nulll pointer 
        r[0]=new rectangle();
        System.out.println("Area: "+ r[0].getArea());
        r[0]=new rectangle(20, 40);
        System.out.println("Area: "+ r[0].getArea());

    }
}
