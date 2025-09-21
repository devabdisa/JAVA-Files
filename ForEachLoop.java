public class ForEachLoop {
  public static void main(String[] args) {
    int[] numbers = {1, 2, 3, 4, 5};
    int sum = 0;
    for (double number : numbers) {
      sum += number;
      System.out.print(number+" "); 

    }
    System.out.println();
    System.out.println("The sum of the numbers is: " + sum);
  }  
}
