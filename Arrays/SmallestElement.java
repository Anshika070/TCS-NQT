class SmallestElement {
    public static int minElement(int[] arr) {
        int min = Integer.MAX_VALUE;  
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    public static void main(String[] args) {  
        int arr[] = {5, 2, 8, 9, 3};
        System.out.println(minElement(arr));
    }
}
