package arrays;

import java.util.Scanner;

public class secondmaximumelement {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
       int max=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]>arr[0])
                max=arr[i];
        }
        System.out.println(max);
       int smax=arr[1];
        for(int i=0;i<n;i++){
            if(arr[i]>smax&&arr[i]!=max)
                smax=arr[i];}
                System.out.println(smax);

    }
}
