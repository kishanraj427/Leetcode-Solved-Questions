// 162. Find Peak Element

/*  
0ms -> Beats 100%
Memory 43.44MB -> Beats 83.52%
*/

class Solution {
    public int findPeakElement(int[] arr) {
        int s = 0, e = arr.length - 1;
        while(s <= e) {
            int mid = s + (e-s) / 2;
            if(isNotStart(arr, mid, s) && isNotEnd(arr, mid, e)) return mid;
            if(isNotStart(arr, mid, s) && !isNotEnd(arr, mid, e)) s = mid + 1;
            else e = mid - 1;
        }
        return e;
    }

    public boolean isNotStart(int[] arr, int mid, int s) {
        if(s != mid && arr[mid -1] < arr[mid]) return true;
        if(s == mid) return true;
        return false;
    }

    public boolean isNotEnd(int[] arr, int mid, int e) {
        if(e != mid && arr[mid] > arr[mid + 1]) return true;
        if(e == mid) return true;
        return false;
    }
}
