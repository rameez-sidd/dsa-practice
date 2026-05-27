public class MinElementInArray {
    
    public static void main(String[] args) {
        int[] arr = {23, 78, 43, 97, 12, 8, 65};
        System.out.println(minElement(arr));
    }

    static int minElement(int[] arr){
        int min = arr[0];

        for(int i=1; i<arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }

        return min;
    }
}
