class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int s1l = s1.length();
        if(s2.length() < s1l) return false;

        int[] s1a = new int[26];
        for(char c : s1.toCharArray()) {
            s1a[c-'a']++;
        }

        for(int l=0;l<s2.length();l++) {
            int r = l+s1l;
            if(r>s2.length()) return false;
            String ss = s2.substring(l,r);
            int[] s2a = new int[26];
            for(char c : ss.toCharArray()) {
                s2a[c-'a']++;
            }
            if(Arrays.equals(s1a,s2a)) return true;
        }
        return false;
    }
}
