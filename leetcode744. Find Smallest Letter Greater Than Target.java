// 744. Find Smallest Letter Greater Than Target

/*  
0ms -> Beats 100%
Memory 46.01MB -> Beats 14.30%
*/

class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int s = 0, e = letters.length - 1; 
        if(letters[e] < target) return letters[0];
        while(s <= e) {
            int m = s + (e - s) / 2;
            if(target < letters[m]) e = m - 1;
            else s = m + 1;
        }
        return letters[s % letters.length];
    }
}
