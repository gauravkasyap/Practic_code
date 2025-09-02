public class Solution {
    public void sortColors(int[] nums) {
        int[] colour = {0,1,2};
        int[] arry = new  int[nums.length];
        int index = 0;
        System.arraycopy(nums, 0, arry, 0, arry.length);
        for (int k : colour) {
            for (int num : arry) {
                if (k == num)
                     nums[index++] = num;
            }
        }
        for (int j : nums) {
            System.out.print(j + " ");
        }
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] num = {2,0,2,1,1,0};
        solution.sortColors(num);
    }
}
