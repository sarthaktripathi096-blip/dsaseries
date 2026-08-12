package arrays;

import java.util.Scanner;

public class minimumelementinarray {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size:");
        int n =sc.nextInt();
        //entering array elements
        int[] arr =new int[n];
        System.out.println("enter array elements");
        for(int i=0;i<n;i++){
            arr[i] =sc.nextInt();
        }
       int min=arr[0];
        for(int i=0;i<n;i++){
            if(min>arr[i])
                min=arr[i];
        }
        System.out.println(min);
    }
}
