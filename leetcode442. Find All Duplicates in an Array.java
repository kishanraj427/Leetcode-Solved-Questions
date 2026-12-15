// 442. Find All Duplicates in an Array

/*  
7ms -> Beats 56.29%
Memory 57.04MB -> Beats 79.95%
*/

class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int i = 0;
        while(i < nums.length) {
            if(i == nums[i] - 1) {
                i++;
            } else {
                swap(nums, i, nums[i] - 1);
                if(nums[i] == nums[nums[i] - 1]) i++;
            }
        }
        List<Integer> list = new ArrayList<>();
        for(int inx = 0; inx < nums.length; inx++) {
            if(nums[inx] - 1 != inx) list.add(nums[inx]);
        }
        return list;
    }

    public void swap(int[] array, int i, int j) {
      int temp = array[i];
      array[i] = array[j];
      array[j] = temp;
    }

}
