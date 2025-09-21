package PackageLOOP;
public class loop{
    public static void main(String[] arg){
        int i;
        int n = 10; 
        for( i=1; i<=n; i++){
            for(int j=1 ; j<=n-i; j++)   
                System.out.print(" "); 
                for(int k=1; k<=2*i-1; k++){
                     System.out.print("*");
            }
        System.out.println();
    }
    for (i = n - 1; i >= 1; i--) {
        // Print leading spaces
        for (int j = 1; j <= n- i; j++) {
            System.out.print(" ");
        }
        // Print asterisks
        for (int k = 1; k <= (2 * i - 1); k++) {
            System.out.print("*");
        }
        // Move to the next line
        System.out.println();
    }


System.out.println();
System.out.println();
System.out.println();
System.out.println("--------------------");
System.out.println();
System.out.println();
System.out.println();


    for( i=0; i<n; i++){
        for(int j=1 ; j<=n-i; j++)   
            System.out.print(" "); 
            for(int k=0; k<=i; k++){
                 System.out.print("*");
        }
    System.out.println();
}

System.out.println();
System.out.println();
System.out.println();
System.out.println("--------------------");
System.out.println();
System.out.println();
System.out.println();


        // Upper part of the rhombus
        for ( i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Print asterisks
            for (int k = 1; k <= n; k++) {
                System.out.print("*");
            }
            // Move to the next line
            System.out.println();
        }

        // Lower part of the rhombus
        for (i = 1; i < n; i++) {
            // Print leading spaces
            for (int j = 1; j <= i; j++) {
                System.out.print(" ");
            }
            // Print asterisks
            for (int k = 1; k <= n; k++) {
                System.out.print("*");
            }
            // Move to the next line
            System.out.println();
        }
        System.out.println();
System.out.println();
System.out.println();
System.out.println("--------------------");
System.out.println();
System.out.println();
System.out.println();

                int size = 5; // Size of the square
        
                for ( i = 1; i <= size; i++) {
                    for (int j = 1; j <= size; j++) {
                        // Print '*' for the border and spaces inside
                        if (i == 1 || i == size || j == 1 || j == size) {
                            System.out.print("*");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println(); // Move to the next line
                }
        System.out.println();
        System.out.println();
            }
        public  static void Vshape(){
            int i;
            int n=5;
                System.out.println("Vshape");
                for ( i = 1; i <= n; i++) {
                    // Print leading spaces on the left
                    for (int j = 1; j < i; j++) {
                        System.out.print(" ");
                    }
                    // Print the left side of the V
                    System.out.print("*");
                    // Print spaces between the arms of the V
                    for (int j = 1; j <= (2 * (n - i)); j++) {
                        System.out.print(" ");
                    }
                    // Print the right side of the V
                    if (i != n) { // Avoid printing the second * on the last line
                        System.out.print("*");
                    }
                    System.out.println(); // Move to the next row
                }
    }
}

