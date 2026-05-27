// Given a mountain array mountainArr, return the minimum index such that mountainArr.get(index) == target. If such an index does not exist, return -1.
// Input: array = [1,2,3,4,5,3,1], target = 3
// Output: 2
public class FindInMountainArray {
    public static void main(String[] args) {
        int[] mountainArr = {1, 2, 3, 4, 5, 3, 1};
        int target = 3;
        int ans = findInMountainArray(mountainArr, target);
        System.out.println(ans);
    }
    
    public static int findInMountainArray(int[] arr, int target){
        int peak = findPeak(arr);
        int ans = binarySearch(arr, target, 0, peak);
        if(ans == -1){
            ans = orderAgnosticBinarySearch(arr, target, peak+1, arr.length-1);
        }

        return ans;
          
    }

    public static int findPeak(int[] arr){
        int s = 0;
        int e = arr.length-1;

        while(s < e){
            int mid = s + ( e - s )/2;
            if(arr[mid] > arr[mid + 1]){   // we are in the second half or decreasing part 
                e = mid;
            } else{
                s = mid + 1;
            }
        }

        return s;
    }

    static int binarySearch(int[] arr, int target, int s, int e){
       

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

    static int orderAgnosticBinarySearch(int[] arr, int target, int s, int e) {
        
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
