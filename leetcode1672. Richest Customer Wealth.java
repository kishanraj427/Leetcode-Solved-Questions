// 1672. Richest Customer Wealth

/*  
0ms -> Beats 100%
Memory 44.13MB -> Beats 33.79%
*/

class Solution {
    public int maximumWealth(int[][] accounts) {
        int max = 0;
        for(int[] x : accounts) {
            int val = sum(x);
            if(max < val) max = val;   
        }
        return max;
    }

    public int sum(int[] money){
        int sum = 0;
        for(int x : money) sum += x;
        return sum;
    }
}
