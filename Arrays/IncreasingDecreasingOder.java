import java.util.Arrays;

public class IncreasingDecreasingOder {
   public static void incDecOrder(int arr[]){
    Arrays.sort(arr);
    int n=arr.length;
    for(int i=n/2,j=n-1;i<j;i++,j--){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    for(int i=0;i<n;i++){
        System.out.print(arr[i]);
    }
   }
    public static void main(String[] args) {
        int arr[]={2,7,1,6,3,0,9,8,4,5};
        incDecOrder(arr);
    }
}
