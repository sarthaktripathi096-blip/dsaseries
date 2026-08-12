package recursion;

import java.util.Scanner;

public class powerlinear {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the base");
        int a=sc.nextInt();
        System.out.println("enter the power");
        int b=sc.nextInt();
        System.out.println(a +" raised to the power "+ b +" is "+pow(a,b));
    }

    static int pow(int a,int b) {
        if(b==0)return 1;
        return a*pow(a,b-1);

    }
}



