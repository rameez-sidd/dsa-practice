import java.util.Arrays;

public class CyclicSort {
    public static void main(String[] args) {
        int[] arr = {3, 1, 5, 4, 2};
        System.out.println("Before Sorting : " + Arrays.toString(arr));
        cyclicSort(arr);
        System.out.println("After Sorting : " + Arrays.toString(arr));
    }

    static void cyclicSort(int[] arr){
        int i = 0;
        while( i < arr.length){
            int correctIndex = arr[i] - 1;
            if(arr[i] != arr[correctIndex]){
                // swap
                int temp = arr[i];
                arr[i] = arr[correctIndex];         
                arr[correctIndex] = temp;
            } else {
                i++;
            }
        }
    }
}
