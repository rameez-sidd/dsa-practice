public class CeilingOfNumber {
    public static void main(String[] args) {
        int[] arr = {1, 2, 8, 10, 10, 12, 19};
        int target = 21;
        int result = findCeiling(arr, target);
        System.out.println("The ceiling of " + target + " is: " + result);
    }

    public static int findCeiling(int[] arr, int target){

        if(target > arr[arr.length - 1]){
            return -1; // No ceiling exists
        }

        int s = 0;
        int e = arr.length - 1;

        while (s <= e) {
            int mid = s + (e-s)/2;

            if(arr[mid] == target){
                return arr[mid];
            }
            else if(target > arr[mid]){
                s = mid + 1;
            }
            else{
                e = mid - 1;
            }

        }

        return arr[s]; 
    }
}