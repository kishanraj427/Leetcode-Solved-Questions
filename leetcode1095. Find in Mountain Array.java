// 1095. Find in Mountain Array

/*  
0ms -> Beats 100%
Memory 46.08MB -> Beats 53.91%
*/


/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int peak = findPeakElement(mountainArr);
        int f = binarySearch(true, mountainArr, 0, peak, target);
        int l = binarySearch(false, mountainArr, peak + 1, mountainArr.length() - 1, target);
        if(f == l && f < 0) return -1;
        else if(f > -1 && l > -1) return min(f, l);
        else return max(f, l);
    }

    public int binarySearch(boolean start, MountainArray mountainArr, int s, int e, int t) {
        while(s <= e) {
            int m = s + (e - s) / 2;
            if(mountainArr.get(m) == t) return m;
            else if(mountainArr.get(m) > t) {
                if(start) e = m - 1;
                else s = m + 1;
            }
            else {
                if(start) s = m + 1;
                else e = m - 1;
            }
        }
        return -1;
    }

    public int min(int a , int b) {
        return a < b ? a : b;
    }

    public int max(int a , int b) {
        return a < b ? b : a;
    }

    public int findPeakElement(MountainArray arr) {
        int s = 0, e = arr.length() - 1;

        while(s < e) {
            int mid = s + (e - s) / 2;

            if(arr.get(mid) < arr.get(mid + 1)) {
                s = mid + 1;
            } else {
                e = mid;
            }
        }

        return s;
    }
}
