// with new array Time: O(n log n), Space: O(n)
class Solution {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int[] newarr = new int[n];
        newarr[0]=1;
       
       for(int i =1;i<n;i++){
        newarr[i]= Math.min(arr[i],newarr[i-1]+1);
       }
        return newarr[n-1];
    }
}

// without  new array Time: O(n log n), Space: O(1)
// class Solution {
//     public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
//         Arrays.sort(arr);
//         int n = arr.length;
//         for(int i =1;i<n;i++){
//             arr[i]= Math.min(arr[i],arr[i-1]+1);
//         }
//         return arr[n-1];
//     }
// }
