public class SecondSmallestElement {
    public static int secondminElement(int[] arr) {
        int min = Integer.MAX_VALUE;
        int secondmin = Integer.MAX_VALUE;
         int n=arr.length;
        if(n<2) return -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                secondmin=min;
                min = arr[i];
            }
            else if(arr[i]<secondmin && arr[i]!=min){
                secondmin=arr[i];
            }
        }
        return secondmin;
    }

    public static void main(String[] args) {  
        int arr[] = {5, 2, 8, 9, 3};
        System.out.println(secondminElement(arr));
    }
}


