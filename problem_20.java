// import java.util.scanner
import java.util.Arrays;
public class problem_20 {
    public static void main(String[] args) {
        int[] nums = {3, 2, 1, 4};
        int k = 5;
        problem_20 obj = new problem_20();
        int[] result = obj.rearrangeArray(nums, k);
        System.out.println(Arrays.toString(result));
    }
    public int[] rearrangeArray(int[] nums, long k) {

        Arrays.sort(nums);

        long sum = 0;

        // Check ascending order
        boolean valid = true;

        for (int num : nums) {
            sum += num;

            if (sum == k) {
                valid = false;
                break;
            }
        }

        if (valid) {
            return nums;
        }

        // Try descending order
        reverse(nums);

        sum = 0;

        for (int num : nums) {
            sum += num;

            if (sum == k) {
                return new int[0];
            }
        }

        return nums;
    }

    public void reverse(int[] nums) {

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}
