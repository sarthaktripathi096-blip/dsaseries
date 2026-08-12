package arrays;

public class reversearray {
    static void main() {
        int[] arr ={1,2,3,4,5};
        int n=arr.length;
        int i=0,j=n-1;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        int k=0;
        while(k<arr.length){
            System.out.print(arr[k]+" ");
            k++;
        }

    }
}
