// 1295. Find Numbers with Even Number of Digits

/*  
1ms -> Beats 99.88%
Memory 43.96MB -> Beats 72.84%
*/

class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int x : nums) {
            if(evenNum(x)) count++; 
        }   
        return count;
    }

    public boolean evenNum(int num) {
        int count = 0;
        while(num > 0) {
            num /= 10;
            count++;
        }
        return count % 2 == 0;
    }
}
