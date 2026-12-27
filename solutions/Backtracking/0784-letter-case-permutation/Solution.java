class Solution {
        List<String> ans = new ArrayList<>();
        
    public List<String> letterCasePermutation(String s) {
    
        permutation("",s,0);
        return ans;
        
    }
    void permutation(String temp,String s,int n){
            if (n == s.length()) 
            {
                ans.add(temp);
                return;
            }
       char ch = s.charAt(n);

        if (Character.isLetter(ch)) {
            permutation(temp + Character.toLowerCase(ch), s, n + 1);
            permutation(temp + Character.toUpperCase(ch), s, n + 1);
        } else {
            permutation(temp + ch, s, n + 1);
        }
    }
}