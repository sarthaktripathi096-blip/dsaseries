package recursion;

import java.util.Scanner;

public class decreasingincreasing {
    static int n;
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        print(5);
    }

    static void print(int n) {
        if(n==0) return;
        System.out.print(n);
        print(n-1);
        if(n!=1)System.out.print(n);





    }




}
