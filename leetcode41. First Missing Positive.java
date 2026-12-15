// 41. First Missing Positive

/*  
2ms -> Beats 83.09%
Memory 85.480MB -> Beats 33.31%
*/

class Solution {
    public int firstMissingPositive(int[] nums) {
        int i = 0;
        while(i < nums.length) {
            if(nums[i] < 1 || nums[i] >= nums.length) {
                i++;
            } else {
                swap(nums, i, nums[i]-1);
                if(i == nums[i] - 1 || (nums[i] > 0 && nums[i] <= nums.length && nums[i] == nums[nums[i] - 1])) i++;
            }
        }
        int in = 1;
        for(int x : nums) {
            if(in != x) return in;
            in++;
        }
        return in;
    }

    public void swap(int[] array, int i, int j) {
      int temp = array[i];
      array[i] = array[j];
      array[j] = temp;
    }
}
