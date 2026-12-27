class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] temp = arr.clone();
        Arrays.sort(temp);

        HashMap<Integer,Integer> map = new HashMap<>();
        int rank = 1;

        for(int num : temp){
            if(!map.containsKey(num)){
                map.put(num, rank++);
            }
        }

        for(int i=0;i<arr.length;i++){
            arr[i] = map.get(arr[i]);
        }

        return arr;
    }
}
// tle brute force
// class Solution {
//     public int[] arrayRankTransform(int[] arr) {

//         int n = arr.length;
//         int[] rank = new int[n];
//         boolean[] used = new boolean[n];

//         int lowRank = 1;

//         while (true) {

//             Integer minVal = null;

//             // unused elements me minimum value dhoondo
//             for (int i = 0; i < n; i++) {
//                 if (!used[i]) {
//                     if (minVal == null || arr[i] < minVal) {
//                         minVal = arr[i];
//                     }
//                 }
//             }

//             if (minVal == null) break; // sab process ho gaye

//             // minimum value wale sab elements ko same rank do
//             for (int i = 0; i < n; i++) {
//                 if (!used[i] && arr[i] == minVal) {
//                     rank[i] = lowRank;
//                     used[i] = true;
//                 }
//             }

//             lowRank++;
//         }

//         return rank;
//     }
// }