import java.util.Arrays;

public class FirstAndLastPos {
    public static void main(String[] args) {
        int[] nums = { 1, 2, 2, 8, 8, 8, 8, 10 };
        int target = 9;
        int[] ans = search(nums, target);
        System.out.println(Arrays.toString(ans));
    }

    static int[] search(int[] nums, int target) {
        int[] ans = { -1, -1 };

        ans[0] = searchPosition(nums, target, true); // true means find first position
        ans[1] = searchPosition(nums, target, false); // false means find last position

        return ans;
    }

    static int searchPosition(int[] nums, int target, boolean findFirst) {
        int s = 0;
        int e = nums.length - 1;
        int ans = -1;

        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (target > nums[mid]) {
                s = mid + 1;
            } else if (target < nums[mid]) {
                e = mid - 1;
            } else {
                ans = mid; // possible answer found
                if (findFirst) {
                    e = mid - 1;
                } else {
                    s = mid + 1;
                }
            }
        }

        return ans;
    }
}
