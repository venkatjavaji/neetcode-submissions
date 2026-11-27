class Solution {
    public String longestPalindrome(String s) {
        //trying in BruteForce way

        String result = "";
        int maxLength = 0;
        for(int i=0;i<s.length();i++) {
            for(int j=i;j<s.length();j++) {
                int curLen = j-i+1;
                if(curLen>maxLength && isPalindrome(s, i, j)) {
                    maxLength = curLen;
                    result = s.substring(i,j+1);
                }
            }
        }
        return result;
    }


    boolean isPalindrome(String s, int l, int r) {

        while(l<r) {
            if(s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
