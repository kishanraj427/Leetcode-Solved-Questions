// 448. Find All Numbers Disappeared in an Array

/*  
7ms -> Beats 55.50%
Memory 66.51MB -> Beats 70.01%
*/

class Solution {
    public List<Integer> findDisappearedNumbers(int[] array) {
        int i = 0;
        int last = array.length - 1;
        while(i < array.length) {
            if(array[i]-1 == i) {
                i++;
            }
            else {
                swap(array, i, array[i] - 1);
                if(array[i] == array[array[i]-1]) i++;
            }
        }
        List<Integer> list = new ArrayList<>();
        for(int j = 1; j <= array.length; j++) {
            if(j == array[j-1]) continue;
            else list.add(j);
        }
        return list;
    }

    public void swap(int[] array, int i, int j) {
      int temp = array[i];
      array[i] = array[j];
      array[j] = temp;
    }
}
