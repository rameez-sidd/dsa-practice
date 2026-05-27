

import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {3, 9, 12, 89, 34, 23, 54, 40};
        Arrays.sort(arr);
        System.err.println(Arrays.toString(arr));
        System.out.println(binarySearch(arr, 40 ));
    }

    static int binarySearch(int[] arr, int target){
        int s = 0;
        int e = arr.length - 1;

        while (s <= e) {
            int mid = s + (e-s)/2;

            if(arr[mid] == target){
                return mid;
            }
            else if(target > arr[mid]){
                s = mid + 1;
            }
            else{
                e = mid - 1;
            }

        }

        return -1;
    }
}
