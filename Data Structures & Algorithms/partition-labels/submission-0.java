class Solution {
    public List<Integer> partitionLabels(String s) {

        List<Integer> partitions = new ArrayList<>();

        for(int i=0;i<s.length();i++) {

            int endIndex = s.lastIndexOf(s.charAt(i));
            int startIndex = i;

            for(int j=startIndex+1; j<endIndex; j++) {

                int endIndexNextChar = s.lastIndexOf(s.charAt(j));

                if(endIndexNextChar>endIndex) {
                    endIndex = endIndexNextChar;
                }

            }
            partitions.add(endIndex-startIndex+1);
            i = endIndex;
        }
        return partitions;
        
    }
}
