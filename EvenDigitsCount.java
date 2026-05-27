// In an array, find how many elements are having even number of digits

public class EvenDigitsCount {
    public static void main(String[] args) {
        int[] arr = {12, 3, 123, 140, 1782, -11};
        System.out.println(findCount(arr));
    }
    
    static int findCount(int[] arr){
        int count = 0;
        for(int element : arr){
            if(evenDigit(element)){
                count++;
            }
        }

        return count;
    }

    static boolean evenDigit(int n){
        if(n < 0) {
            n = -n;
        }

        int digits = (int)(Math.log10(n)) + 1;
        if(digits%2 == 0){
            return true;
        } else{
            return false;
        }
    }
}
