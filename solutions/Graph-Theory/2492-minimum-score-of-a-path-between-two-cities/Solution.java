// class Solution {
//     public int minScore(int n, int[][] roads) {
//         int min = Integer.MAX_VALUE;

//         for(int i = 0; i < roads.length; i++){
//             min = Math.min(min, roads[i][2]);
//         }
//         return min;

        
//     }
// }

class Solution {
    public int minScore(int n, int[][] roads) {
        int min = Integer.MAX_VALUE;
        ArrayList<int[]>[] graph = new ArrayList[n + 1];
        for(int i = 0; i <= n; i++){
            graph[i] = new ArrayList<>();
        }
        for(int i = 0; i < roads.length; i++){
            graph[roads[i][0]].add(new int[]{roads[i][1], roads[i][2]});
            graph[roads[i][1]].add(new int[]{roads[i][0], roads[i][2]});
        }
        boolean[] visited = new boolean[n + 1];
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        visited[1] = true;
        while(!q.isEmpty()){
            int city = q.poll();
            for(int[] arr : graph[city]){
                min = Math.min(min, arr[1]);
                if(!visited[arr[0]]){
                    visited[arr[0]] = true;
                    q.add(arr[0]);
                }
            }
        }

        return min;
    }
}