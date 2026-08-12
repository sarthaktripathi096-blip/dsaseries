package basic;

import java.util.Scanner;

public class realno {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number");
        double n= sc.nextDouble();
        int x =(int)n;//type casting
        if(n-x>0) System.out.println("real number");
        else System.out.println("integer");
   }
}
