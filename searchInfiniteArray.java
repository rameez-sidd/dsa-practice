public class searchInfiniteArray {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 12, 14, 18, 23, 28, 32, 39, 43, 49, 54, 65, 78, 90, 102, 139, 169, 180, 230, 300, 400, 500, 600, 650, 690, 708, 734, 812, 988, 999, 1003};
        int target = 65;
        int ans = search(arr, target);
        System.out.println(ans);
    }

    static int search(int[] arr, int target){
        int start = 0;
        int end = 1;

        while(target > arr[end]){
            int prevStart = start;
            start = end + 1;
            end = end + (end - prevStart + 1)*2;
        }

        return binarySearch(arr, target, start, end);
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
