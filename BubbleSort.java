import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {-1, 7, 0, -54, 8, 43};
        System.out.println("Before Sorting : " + Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println("After Sorting : " + Arrays.toString(arr));
    }

    static void bubbleSort(int[] arr){
        int n = arr.length;
        for(int i=0; i<n; i++){
            boolean swapped = false;
            for(int j=1; j<n-i; j++){
                if(arr[j] < arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    swapped = true;
                }
            }
            if(!swapped) {
                break; // If no two elements were swapped, the array is sorted
            }
        }
    }
}
