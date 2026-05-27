public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 3, 10, 34, 78, 12, 56, 98, 54, 62, 43, 27};
        System.out.println("Before Sorting : " + java.util.Arrays.toString(arr));
        insertionSort(arr);
        System.out.println("After Sorting : " + java.util.Arrays.toString(arr));
    }

    static void insertionSort(int[] arr){
        int n = arr.length;
        for(int i=0; i<n-1; i++){
            for(int j=i+1; j>0; j--){
                if(arr[j] < arr[j-1]){
                    // Swap arr[j] and arr[j-1]
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                } else {
                    break; // If the current element is in the correct position, break out of the inner loop
                }
            }
        }
    }
}
