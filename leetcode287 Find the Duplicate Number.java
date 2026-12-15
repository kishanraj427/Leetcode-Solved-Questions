// 287. Find the Duplicate Number

/*  
7ms -> Beats 40.80%
Memory 82.38MB -> Beats 58.02%
*/

class Solution {
    public int findDuplicate(int[] nums) {
        int i = 0;
        while(i < nums.length) {
            if(i == nums[i] - 1) {
                i++;
            }
            else {
                swap(nums, i, nums[i] - 1);
                if(nums[i] == nums[nums[i] - 1]) i++;
            }
        }
        return nums[nums.length-1];
    }

    public void swap(int[] array, int i, int j) {
      int temp = array[i];
      array[i] = array[j];
      array[j] = temp;
    }
}
