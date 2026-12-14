// 268. Missing Number

/*  
1ms -> Beats 27.54%
Memory 46.83MB -> Beats 45.62%
*/

class Solution {
    public int missingNumber(int[] array) {
        int i = 0;
        int last = array.length;
        while(i < array.length) {
            if(array[i] == i || array[i] == last) {
                i++;
            }
            else {
                swap(array, i, array[i]);
            }
        }
        i = 0;
        while(i < array.length) {
            if(i == array[i]) i++;
            else return i;
        }
        return last;
    }

    public void swap(int[] array, int i, int j) {
      int temp = array[i];
      array[i] = array[j];
      array[j] = temp;
    }
}
