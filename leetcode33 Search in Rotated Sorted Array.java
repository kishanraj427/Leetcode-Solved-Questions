// 33. Search in Rotated Sorted Array

/*  
0ms Beats -> 100%
Memory 43.42MB -> Beats 24.71%
*/

class Solution {
    public int search(int[] nums, int target) {
        int leak = findLeak(nums);
        int f = findTarget(nums, target, 0 , leak-1);
        int l = findTarget(nums, target, leak , nums.length - 1);
        return Math.max(f, l);
    }

    public int findTarget(int[] nums, int t, int s, int e) {
        while(s <= e) {
            int m = s + (e-s)/2;
            if(nums[m] == t) return m;
            else if(nums[m] > t) e = m - 1;
            else s = m + 1;
        }
        return -1;
    }

    public int findLeak(int[] nums) {
        int s = 0, e = nums.length - 1;
        while(s < e) {
            int m = s + (e - s) / 2;
            if(nums[m] > nums[e]) s = m + 1;
            else e = m;
        }
        return s;
    }
}
