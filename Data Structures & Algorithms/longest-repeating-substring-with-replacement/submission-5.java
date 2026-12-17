class Solution {
    public int characterReplacement(String s, int k) {

        /**
        1. characters_need_to_be_changed = window_size-max_frequency
        2. if character_needed_to_be_changed > k
            reduce window_size
        **/

        Map<Character,Integer> map = new HashMap<>();

        int l = 0;
        int best = 0;
        int max_freq = 0;

        for(int r = 0;r<s.length(); r++) {

            char cur = s.charAt(r);
            map.put(cur, map.getOrDefault(cur,0)+1);
            int freq = map.get(cur);
            max_freq = Math.max(max_freq , freq);

            int window_size = r-l+1;
            int needed = window_size - max_freq;

            if(needed > k) {
                char left_char = s.charAt(l);
                map.put(left_char, map.get(left_char)-1);
                l++;
            }
            best = Math.max(best,r-l+1);

        }
        return best;
        
    }
}
