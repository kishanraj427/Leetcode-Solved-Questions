// 58. Length of Last Word

/*  
Runtime 0ms -> Beats 100%
Memory 42.52MB -> Beats 47.32%
*/

class Solution {
    public int lengthOfLastWord(String s) {
        int n = s.length();
        int i = n - 1;
        int len = 0;

        while(i >= 0 && s.charAt(i) == ' '){
            i--;
        }
        while(i >= 0 && s.charAt(i) != ' '){
            len++;
            i--;
        }
        return len;
    }
}
