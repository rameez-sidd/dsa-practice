public class splitArrayLargestSum {
    public static void main(String[] args) {
        int[] arr = {7, 2, 5, 10, 8};
        int k = 2;
        int ans = splitArray(arr, k);
        System.out.println(ans);
    }

    public static int splitArray(int[] arr, int k) {
        int s = 0;
        int e = 0;
        for(int element : arr){
            s = Math.max(s, element);   // this gives the max element in the array
            e += element;                // this gives the sum of all elements in the array              
        }

        while(s < e){
            int mid = s + (e - s) / 2;

            int sum = 0;
            int noOfSubArray = 1;
            for(int element : arr){
                if(sum + element > mid){
                    // create a new subarray
                    sum = element;
                    noOfSubArray++;
                } else {
                    sum += element; // add to the current subarray
                }
            }

            if(noOfSubArray > k){
                // we need to increase the sum
                s = mid + 1;
            } else {
                // we can try to minimize the sum or we need to decrease the sum
                e = mid;
            }
        }

        return e;
    }
}
