// 645. Set Mismatch

/*  
3ms -> Beats 66.77%
Memory 47.07MB -> Beats 61.58%
*/

class Solution {
    public int[] findErrorNums(int[] nums) {
        int i = 0;
        while(i < nums.length) {
            if(i == nums[i] - 1) {
                i++;
            } else {
                swap(nums, i, nums[i] - 1);
                if(nums[i] == nums[nums[i] - 1]) i++;
            }
        }
        int[] data = new int[2];
        int in = 1;
        for(int x : nums) {
            if(x != in) {
                data[0] = x;
                data[1] = in;
                return data;
            }
            in++;
        }
        return data;
    }

    public void swap(int[] array, int i, int j) {
      int temp = array[i];
      array[i] = array[j];
      array[j] = temp;
    }
}
