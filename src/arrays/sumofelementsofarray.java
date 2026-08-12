package arrays;

public class sumofelementsofarray {
    static void main() {
        int[] arr = {2,3,4,5,6};
//        int[] arr = new int[4];
//        for(int i=0;i<4;i++)
        int sum =0;
        for(int i=0;i<=4;i++){

            sum+=arr[i];
        }
        System.out.println(sum);
    }
}
