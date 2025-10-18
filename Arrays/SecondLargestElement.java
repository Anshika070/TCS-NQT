public class SecondLargestElement {
  public static int secondmaxElement(int[] arr) {
        int max = Integer.MIN_VALUE;
        int secondmax = Integer.MIN_VALUE;
        int n=arr.length;
        if(n<2) return -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                secondmax=max;
                max = arr[i];
            }
            else if(arr[i]>secondmax && arr[i]!=max){
                secondmax=arr[i];
            }
        }
        return secondmax;
    }

    public static void main(String[] args) {  
        int arr[] = {5, 2, 8, 9, 3};
        System.out.println(secondmaxElement(arr));
    }
}