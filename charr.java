
public class charr {
    public static void main(String[] args) {
        int[] s=getArrayNum();
       // printArr(s);
        char[] a=convertToCharArray(s);
        //printCharArr(a);
        System.out.println();
        printCHNUM(s, a);
    }
    public static int[] getArrayNum(){
        int[] num= new int[66];
        for(int i=0; i<=65;i++ ){
         num[i]=i+65;   
        }
        return num;

    }
    public static void printArr(int[] x){
        for(int i=0; i<x.length; i++){
            System.out.print(x[i]+" ");
        }
    }
    public static char[] convertToCharArray(int[] x){
       char[] t=new char[x.length];
       for(int i=0; i<x.length; i++){
        t[i]=(char)x[i];
       }
       return t;
    }
    public static void printCharArr(char[] x) {
        System.out.println("\nCharacter Array:");
        for (int i = 0; i < x.length; i++) {
            System.out.print(x[i] + " ");
        }
    }
    public static void printCHNUM(int d[], char[]f){
        for(int i=0;i<d.length;i++){
            System.out.println(d[i]+"="+f[i]);
        }
    }


}
