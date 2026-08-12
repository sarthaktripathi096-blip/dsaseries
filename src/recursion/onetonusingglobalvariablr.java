package recursion;

import java.util.Scanner;

public class onetonusingglobalvariablr {
    static int n;
    static void main() {
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        print(n);
    }

    static void print(int n) {
        if(n==0)return;
        print(n-1);

        System.out.println(n);



    }
}
