package arrays;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class arraylistinjavabasics {
    static void main() {
        ArrayList<Integer> arr=new ArrayList<>();
        arr.add(25);
        arr.add(24);
        arr.add(23);
        arr.add(22);
        arr.add(21);
        System.out.println(arr.get(2));
        arr.set(2,20);      //array lane ke lye
        System.out.println(arr.get(2));
        System.out.println(arr);
        for(int ele :arr){
            System.out.println(ele+" ");
        }
        int n=arr.size();      //loop chalake array print karne ke liye
        for(int i=0;i<n;i++){
            System.out.println(arr.get(i)+" ");
        }
        arr.add(78);   //element add krne ke liye
        System.out.println(arr);
        arr.add(1,100); //element add karne ke liye usi index par
        System.out.println(arr);
        arr.remove(1);
        System.out.println(arr);
        int i=0; int j=arr.size()-1;
        while
        (i<j){
            int temp=arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--;
        }




        // Collections.reverse(arr); //reverse karne ke liye
        System.out.println(arr);
    }
}
