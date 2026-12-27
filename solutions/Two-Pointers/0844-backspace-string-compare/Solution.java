class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character>st = new Stack<>();
        Stack<Character>at = new Stack<>();
        for(char ch : s.toCharArray()){
            if (ch == '#') {
                if (!st.isEmpty()) {
                    st.pop();
                }
            } else {
                st.push(ch);
            }
        
        }
         for(char c : t.toCharArray()){
            if (c == '#') {
                if (!at.isEmpty()) {
                    at.pop();
                }
            } else {
                at.push(c);
            }
        }
        return st.equals(at);
        
        
    }
}