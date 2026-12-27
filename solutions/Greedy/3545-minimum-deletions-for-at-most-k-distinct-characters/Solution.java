class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> freq = new HashMap<>();

        for (char ch : s.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }
        if (freq.size() <= k) {
            return 0;
        }
        int arr[] = new int[freq.size()];
        int i = 0;
        for (int a : freq.values()) {
            arr[i] = a;
            i++;
        }

        Arrays.sort(arr);
        int ans = 0;

        for (int j = 0; j < freq.size() - k; j++) {
            ans += arr[j];
        }

        return ans;

    }
}