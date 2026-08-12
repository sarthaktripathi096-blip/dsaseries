package arrays;

public class missingelement {
    static void main() {
    int[] arr= {1,2,3,4,6};
    int n= arr.length+1;
   int sum=n*(n+1)/2;
        System.out.println(sum);
        int arraysum =0;
        for(int i=0;i<arr.length;i++){
            arraysum+=arr[i];
        }
        System.out.println("missing number is:");
        System.out.println((double)(sum-arraysum));

    }
}
