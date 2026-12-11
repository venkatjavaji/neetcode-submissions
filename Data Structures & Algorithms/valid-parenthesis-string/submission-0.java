class Solution {
    public boolean checkValidString(String s) {

        Deque<Integer> open = new ArrayDeque<>();
        Deque<Integer> star = new ArrayDeque<>();

        for(int i=0;i<s.length();i++) {

            if(s.charAt(i) == '(') {
                open.push(i);
            } else if(s.charAt(i) == '*') {
                star.push(i);
            } else {
                if(!open.isEmpty()) {
                    open.pop();
                } else if(!star.isEmpty()) {
                    star.pop();
                } else {
                    return false;
                }
            }
        }
        // match leftover '(' with a '*' that appears AFTER it
        while(!open.isEmpty() && !star.isEmpty()) {
            if(open.pop() > star.pop()) return false; // '*' is before '(' cant close it..
        }
        
        return open.isEmpty();
    }
}
