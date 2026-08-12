package basic_sorting;

public class pushzeroestoend {
    static void main() {
        int[] arr={0,1,2,3,0,4,5,0};
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int swaps=0;
            for(int j=0;j<n-1-i;j++){
                if(arr[j]==0){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swaps++;
                }
            }
        }
        for(int ele: arr){
            System.out.print(ele+" ");
        }
    }
}
