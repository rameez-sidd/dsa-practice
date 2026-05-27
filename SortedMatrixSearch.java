import java.util.Arrays;

public class SortedMatrixSearch {
    public static void main(String[] args) {
        // sorted row-wise and column-wise matrix search
        int[][] mat = { { 10, 20, 30, 40, 52 },
                        { 15, 25, 35, 45, 58 },
                        { 28, 29, 37, 49, 62 },
                        { 33, 34, 38, 50, 71 } };
        int target = 100;
        int[] ans = search(mat, target);
        System.out.println(Arrays.toString(ans));
    }

    // --------------------- this forms a sorted matrix
    // 10, 20, 30, 40, 52, |
    // 15, 25, 35, 45, 58, |
    // 28, 29, 37, 49, 62, |
    // 33, 34, 38, 50, 71 \ /


    // this also works for a sorted matrix

    static int[] search(int[][] mat, int target) {
        int r = 0;
        int c = mat[0].length - 1;
        while(r < mat.length && c >=0){
            if(mat[r][c] == target){
                return new int[]{r, c};
            }
            else if(target > mat[r][c]){
                r++;
            }
            else{
                c--;
            }
        }

        return new int[]{-1, -1};
    }
}
