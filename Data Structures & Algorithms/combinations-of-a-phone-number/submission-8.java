class Solution {

    private Map<Character,String> phone = Map.of('2',"abc",
    '3', "def",
    '4', "ghi",
    '5', "jkl",
    '6', "mno",
    '7',"pqrs",
    '8', "tuv",
    '9', "wxyz");
    private List<String> result;
    private String digits;

    public List<String> letterCombinations(String digits) {

        this.digits = digits;
        this.result = new ArrayList<>();
        if(this.digits.length() > 0) {
            backtrack("",0);
        }
        return result;
        
    }

    private void backtrack(String path, int index) {
        if(index == digits.length()) {
            result.add(path);
            return;
        }

        for(char c : phone.get(digits.charAt(index)).toCharArray()) {
            backtrack(path+c, index+1);
        }

    }
}
