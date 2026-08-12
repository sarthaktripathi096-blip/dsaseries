package basic;

import java.util.Scanner;

public class absolute {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number");
        int n = sc.nextInt();
        if(n>=0){
            System.out.println(n);
        }
        else{
            System.out.println(-n);
        }
    }
}
