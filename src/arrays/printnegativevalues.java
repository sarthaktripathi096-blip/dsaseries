package arrays;

import java.util.Scanner;

public class printnegativevalues {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter array elements: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();}
            //PRINTING NEGATIVE VALUES
        for(int i=0;i<n;i++){
            if( arr[i]<0)System.out.println(arr[i] +" ");
        }
    }
}
