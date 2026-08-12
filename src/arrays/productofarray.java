package arrays;

import java.util.Scanner;

public class productofarray{
    static void main() {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter array size: ");  //homework
        int n = sc.nextInt();
        int[] arr= new int[n];
        System.out.println("enter array elements");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int product=1;
        for(int i=0;i<n;i++){
            product*=arr[i];
        }
        System.out.println(product);
    }
}
