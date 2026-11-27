class Solution {
    public int countSubstrings(String s) {

        int result = 0;

        for(int i=0;i<s.length();i++) {
            //odd-length combo
            int l=i; int r=i;
            while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)){
                l--;
                r++;
                result++;
            }
            // even-length combo
            l=i; r=i+1;
            while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)) {
                l--;
                r++;
                result++;
            }
        }
        return result;  
    }
}
