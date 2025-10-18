import java.util.Arrays;

public class Median {
    public static double median(int[] arr){
        double ans=0;
        Arrays.sort(arr);
        int n=arr.length;
        if(n%2==0){
             ans=(double)(arr[n/2] + arr[(n/2) -1])/2;
        }
        else{
            ans=arr[n/2];
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]= {1,4,3,5,2,6};
        System.out.println(median(arr));
    }
}
