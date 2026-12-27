class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        HashMap<Integer,Integer> ans = new HashMap<>();
        for(int a : arr){
            ans.put(a, ans.getOrDefault(a, 0) + 1);
        }
        HashSet<Integer> set = new HashSet<>();
        for (int freq : ans.values()) {
            if (!set.add(freq)) return false;
        }
        
        return true;
    
        
    }
}