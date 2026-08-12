package arrays;

public class wavearray {
    static void main() {
        int[] arr={1,2,3,4,5,6};
        int n=arr.length;
        for(int i=0;i<arr.length;i+=2){
            if (i==arr.length-1) break;
            int temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;
        }
//        for(int ele: arr){
//            int array=ele;

        for(int k=0;k<arr.length;k++){
            System.out.print(arr[k]);
        }

    }
}
