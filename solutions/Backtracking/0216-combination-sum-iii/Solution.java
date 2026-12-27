class Solution {
    List<List<Integer>>ans = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        BT(temp,k,n,1);
        return ans;
    }
    void BT(List<Integer> temp,int k,int n,int start){
        if(temp.size()==k){
            int sum=0;
            for(int a : temp){
                sum = a+sum;
            }
            if(sum==n){
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        for(int i=start;i<=9;i++){
            temp.add(i);
            BT(temp,k,n,i+1);
            temp.remove(temp.size()-1);

        }
    }
}