public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {3, 9, 12, 89, 34, 23, 54, 40};
        int index = linearSearch(arr, 19);
        System.out.println(index);
    }

    static int linearSearch(int[] arr, int target){
        // edge case
        

        for(int i=0; i<arr.length; i++){
            if(arr[i] == target){
                return i;
            }
        }

        return -1;
    }
}
