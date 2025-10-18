public class Average {
     public static double avg(int arr[]){
        double sum=0;
        int n=arr.length;
        for(int i=0;i<arr.length;i++){
            sum+=(double)arr[i];
        }
        double avg= sum/n;
        return avg;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9};
        System.out.print(avg(arr));
    }
}


