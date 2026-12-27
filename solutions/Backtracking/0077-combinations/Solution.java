class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    List<Integer> temp = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {

        
        BT(temp,n, k,1);
        return ans;
    }
    void BT(List<Integer> temp,int n ,int k,int start){
        if(temp.size()==k){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for (int i = start; i <= n; i++) {

            temp.add(i);          // Choose

            BT(temp, n, k, i + 1); // Explore

            temp.remove(temp.size() - 1); // Undo
        }
    
    }
    
}