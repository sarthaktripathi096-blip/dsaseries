package arrays;

import java.util.Scanner;

public class outputinputarray {
    static void main() {
        Scanner sc = new Scanner(System.in);
//      int[] arr = {-6,-1,-2,-4,-5};
//          System.out.println(arr.length);
//          for(int i=0;i<=4;i++){
//          System.out.print(arr[i]+" ");
//      }
       int[] sarthak = new int[7];
//        // default values
//        for (int i = 0; i < 7; i++) {
//            System.out.print(sarthak[i] + " ");
//        }
        //input
        for (int i = 0; i < 7; i++) {
            System.out.println("enter a numbeer");
            sarthak[i] = sc.nextInt();
        }
        for (int i = 0; i < 7; i++) {
           System.out.print(2*sarthak[i] + " ");// agar hume double chahiye entered array ka
       }
    }
    }
