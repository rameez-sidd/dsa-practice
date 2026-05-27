public class FindPivotInRotation {
    public static void main(String[] args) {
        int[] arr = {5, 6, 7, 0, 1, 2, 4};
        int ans = findPivot(arr);
        System.out.println(ans);
        System.out.println(rotationCount(arr));
        System.out.println(search(arr, 1)); // Should return index of 0
    }

    static int findPivot(int[] arr){
        int s = 0;
        int e = arr.length - 1;
        while(s <= e){
            int mid = s + (e-s)/2;

            if(mid < e && arr[mid] > arr[mid+1]){
                return mid;
            }

            if(mid > s && arr[mid-1] > arr[mid]){
                return mid - 1;
            }

            if(arr[s] < arr[mid]){  // we are in the first half
                s = mid + 1;
            } else {          
                e = mid - 1; 
            }
        }

        return -1;
    }

    static int rotationCount(int[] arr){
        int pivot = findPivot(arr);
        if(pivot == -1){
            return 0;
        } else {
            return pivot + 1; // The number of rotations is the index of the pivot + 1
        }
    }

    static int search(int[] arr, int target){
        int pivot = findPivot(arr);
        if(pivot == -1){
            return binarySearch(arr, target, 0, arr.length - 1);
        }

        if(arr[pivot] == target){
            return pivot;
        }
        
        if(target >= arr[0] && target < arr[pivot]){
            return binarySearch(arr, target, 0, pivot-1);
        } else {
            return binarySearch(arr, target, pivot+1, arr.length - 1);
        }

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
}
