// given a char array and a target.
// Find the smallest letter in the array that is greater than the target.
// If no such letter exists, return the first letter in the array.

// basically, search the array for target, if found return the next letter(if exists),
// else return the first letter in the array.

// if target not found, then return the letter that is just greater than target.


public class SmallestLetter {
    public static void main(String[] args) {
        char[] letters = {'c', 'f', 'k', 'r', 'u'};
        char target = 'x';
        char ans = nextGreatestLetter(letters, target);
        System.out.println(ans);
    }

    static char nextGreatestLetter(char[] letters, char target){
        int s = 0;
        int e = letters.length - 1;

        if(target >= letters[e]){
            return letters[0];
        }

        while(s <= e){
            int mid = s + (e - s) / 2;
            if(letters[mid] == target){
                return letters[mid + 1];
            }
            else if(letters[mid] > target){
                e = mid - 1;
            }
            else {
                s = mid + 1;
            }
        }

        return letters[s];
    }
}
