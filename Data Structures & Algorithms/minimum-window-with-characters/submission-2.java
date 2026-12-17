class Solution {
    public String minWindow(String s, String t) {

        //add the t to a hashmap with count of each character
        Map<Character,Integer> tmap = new HashMap<>();
        for(char c : t.toCharArray()) {
            tmap.put(c, tmap.getOrDefault(c,0)+1);
        }

        //Now, add the characters to smap and compare the count check every time
        // delete the left most character whenever the deletion still matches the character comparision

        Map<Character,Integer> smap = new HashMap<>();
        int l = 0;
        int min_window = Integer.MAX_VALUE;
        int base_left = 0;
        for(int r = 0; r<s.length(); r++) {
            char cchar = s.charAt(r);
            smap.put(cchar, smap.getOrDefault(cchar,0)+1);
            
            while(compareFreq(tmap,smap)) {
                //if the frequencey matched until this window...
                int window = r-l+1;
                if(window < min_window) {
                    min_window = window;
                    base_left = l;
                }

                //remove left_most char and move left forward
                char left_most_char = s.charAt(l);
                smap.put(left_most_char, smap.get(left_most_char)-1);
                l++;
            }
        }
        return min_window == Integer.MAX_VALUE ? "" : s.substring(base_left, base_left+min_window);
        
    }

    boolean compareFreq(Map<Character,Integer> tmap, Map<Character,Integer> smap) {

        for(Map.Entry<Character,Integer> entry : tmap.entrySet()) {

            char c = entry.getKey();
            int rcount = entry.getValue();
            if(smap.getOrDefault(c,0) < rcount) {
                return false;
            }
        }
        return true;
    }
}
