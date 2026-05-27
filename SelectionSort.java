import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 3, 10, 34, 78, 12, 56, 98, 54, 62, 43, 27};
        System.out.println("Before Sorting : " + Arrays.toString(arr));
        selectionSort(arr);
        System.out.println("After Sorting : " + Arrays.toString(arr));
    }

    static void selectionSort(int[] arr){
        int n = arr.length;
        for(int i=0; i < n; i++){
            int last = n- i - 1;
            int maxIndex = max(arr, last);
            swap(arr, maxIndex, last);
        }


    }

    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static int max(int[] arr, int end){
        int max = 0;
        for(int i=1; i<=    end; i++){
            if(arr[i] > arr[max]){
                max = i;
            }
        }

        return max;
    }
}
