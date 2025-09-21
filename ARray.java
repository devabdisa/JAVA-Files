public class ARray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int x[]; // but if it were static int[] x=getArray
        System.out.println("Array elements are: ");
        ARray obj=new ARray();
        obj.printarr(arr);// if it were static      printarr(arr)
        System.out.println();
        x=obj.getArray();
        obj.printarr(x);
        
        }
    
    public  void printarr(int[] num){
        for(int i=0; i<num.length;i++)
        System.out.print(num[i]+", ");
    }
    public  int[] getArray(){
        int[] num={1,2,3,4,5,5,6,8};
        return num;
       
    }
    
}
