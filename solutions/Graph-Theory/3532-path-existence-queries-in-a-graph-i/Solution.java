// class Solution {
//     public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {

//         ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
//         for(int i = 0; i < n; i++){
//             adj.add(new ArrayList<>());
//         }
//         for(int i = 0; i < n; i++){
//             for(int j = i + 1; j < n; j++){
//                 if(Math.abs(nums[i] - nums[j]) <= maxDiff){
//                     adj.get(i).add(j);
//                     adj.get(j).add(i);
//                 }
//             }
//         }
//         boolean ans[] = new boolean[queries.length];
//         for(int i = 0; i <queries.length ; i++){
//             int start = queries[i][0];
//             int end = queries[i][1];
//             boolean visited[] = new boolean[n];
//             dfs(start, adj, visited);
//             ans[i] = visited[end];
//         }
//         return ans;
//     }
//     void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean visited[]){
//         visited[node] = true;
//         for(int neighbour : adj.get(node)){

//             if(!visited[neighbour]){

//                 dfs(neighbour, adj, visited);

//             }
//         }
//     }
// }

class Solution {
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        int[] component = new int[n];
        int compId = 0;
        component[0] = compId;
        for (int i = 1; i < n; i++) {
            if (nums[i] - nums[i - 1] > maxDiff) {
                compId++;
            }
            component[i] = compId;
        }

        boolean[] result = new boolean[queries.length];
        for (int j = 0; j < queries.length; j++) {
            result[j] = (component[queries[j][0]] == component[queries[j][1]]);
        }
        return result;
    }
}