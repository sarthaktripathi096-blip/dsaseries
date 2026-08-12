package basic_sorting;

import java.util.Arrays;

public class commonelements {
    static void main() {
        int[] arr={5,2,4,1,3,6};
        int n=arr.length;
        int target=7;
        Arrays.sort(arr);
        int low=0;int high=n-1;
        while(low<=high){
        int mid=low+(high-low)/2;
        if(arr[mid]==target){
            System.out.println(mid);
            break;
        }
        else if(arr[mid]>target){
            high=mid-1;
        }
        else if(arr[mid]<target){
            low=mid+1;
        }

        }
        System.out.println("target not found");
    }



}
