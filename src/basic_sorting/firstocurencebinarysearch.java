package basic_sorting;

import java.lang.reflect.Array;
import java.util.Arrays;

public class firstocurencebinarysearch {
    static void main() {
        int[] arr={1,2,2,2,3,4,4,4,5,5,5,6,7,8};
        int n=arr.length;
        Arrays.sort(arr);
        int low=0;int high=n-1;int index=-1;
        int target=5;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]>target){
                high=mid-1;
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else if(arr[mid]==target){
                low=mid+1;
                index=mid;
            }

        }
        System.out.println(index);

    }
}
