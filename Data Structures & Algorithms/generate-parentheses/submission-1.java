class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> result = new ArrayList<>();
        backtrack("",0,0,n,result);
        return result;
        
    }

    void backtrack(String path, int open, int close, int n, List<String> result) {

        if(path.length() == 2*n) {
            result.add(path);
            return;
        }

        if(open<n) {
            backtrack(path+"(", open+1,close,n,result);
        }

        if(close<open) {
            backtrack(path+")", open, close+1,n,result);
        }

    }
}
