class Solution {
    List<List<String>>ans = new  ArrayList<>();
    List<String> temp = new ArrayList<>();

    public List<List<String>> partition(String s) {
        BT(temp,s,0);
        return ans;
        
    }
    void BT(List<String> temp ,String s,int start){
        if(start == s.length()){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=start;i<s.length();i++){
            String res = s.substring(start,i+1);
            if(palindrome(res)){
                temp.add(res);
                BT(temp, s, i + 1);
                temp.remove(temp.size() - 1);
            }

        }

    }
    boolean palindrome(String a){
        int l=0;
        int r= a.length()-1;
        
        while(l<r){
            if(a.charAt(l)==a.charAt(r)){
                l++;
                r--;
            }else {
                return false;
            }
        }
        return true;
    }
}