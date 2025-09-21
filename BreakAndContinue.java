public class BreakAndContinue{
    public static void main(String[] args) {
        for(int i=0;i<20;i++){
            if(i%2==0)
            continue;// we are skipping if it is even   and using break means whenever it 
            // whenever the condition is fulfield it iss  going to stop the loop
            System.out.print(i+" ");
        }
        int year=2020;
        if(((year%4==0)&&(year%100!=0))||(year%400==0))
        System.out.println("Leap");
        else
        System.out.println("Common");
    }
}