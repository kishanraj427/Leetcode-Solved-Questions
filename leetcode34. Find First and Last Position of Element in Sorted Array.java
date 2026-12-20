// 34. Find First and Last Position of Element in Sorted Array

/*  
0ms -> Beats 100%
Memory 47.81MB -> Beats 14.42%
*/

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = findTarget(nums, target, true);
        int end = findTarget(nums, target, false);
        return new int[]{first, end};
    }

    public int findTarget(int[] nums, int t, boolean isF) {
        int s = 0, e = nums.length - 1;
        int ans = -1; 
        while(s <= e) {
            int mid = s + (e - s) / 2;
            if(nums[mid] == t) {
                ans = mid;
                if(isF){
                    e = mid - 1;
                } else {
                    s = mid + 1;
                }
            } 
            else if(nums[mid] > t) {
                e = mid - 1;
            } 
            else s = mid + 1;
        }
        return ans;
    }
}
