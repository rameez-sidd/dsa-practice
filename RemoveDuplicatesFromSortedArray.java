
// arr = { 0, 0, 1, 1, 2, 2, 2, 3, 3, 4, 6, 6, 7, 9, 9, 9}

import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray{

    public static void main(String[] args) {
        int[] arr = { 0, 0, 1, 1, 2, 2, 2, 3, 3, 4, 6, 6, 7, 9, 9, 9};
        System.out.println(Arrays.toString(arr));

        removeDuplicates(arr);

        System.out.println(Arrays.toString(arr));
    }
    
    static int removeDuplicates(int[] arr){
        int size = 1;

        for(int i=0; i<size; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[j] > arr[i]){
                    arr[i+1] = arr[j];
                    size++;
                    break;
                } else {
                    continue;
                }
            }
        }

        return size;
    }
}