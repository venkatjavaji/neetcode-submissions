class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] wb = new boolean[n+1];

        wb[0] = true;

        for(int i=1; i<=n;i++) {
            for(int j=0;j<i;j++) {
                if(wb[j] && wordSet.contains(s.substring(j,i))) {
                    wb[i] = true;
                    break;
                }
            }
        }
        
        return wb[n];
    }
}
