import java.util.Arrays;

public class OrderAgnosticBinarySearch {

    public static void main(String[] args) {
        // int[] arr = { 3, 9, 12, 23, 34, 40, 54, 76 };
        int[] arr = { 76, 54, 40, 34, 23, 12, 9, 3 };
        System.out.println(orderAgnosticBinarySearch(arr, 40));
    }

    static int orderAgnosticBinarySearch(int[] arr, int target) {
        int s = 0;
        int e = arr.length - 1;

        boolean isAsc = arr[s] < arr[e];

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            if (isAsc) {
                if (target > arr[mid]) {
                    s = mid + 1;
                } else {
                    e = mid - 1;
                }
            } else {
                if (target > arr[mid]) {
                    e = mid - 1;
                } else {
                    s = mid + 1;
                }
            }

        }

        return -1;
    }
}
