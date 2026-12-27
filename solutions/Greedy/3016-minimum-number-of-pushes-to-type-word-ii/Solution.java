import java.util.*;

class Solution {
    public int minimumPushes(String word) {
        HashMap<Character, Integer> freq = new HashMap<>();

        // Count frequency of each character
        for (char ch : word.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        // Store frequencies and sort in descending order
        List<Integer> list = new ArrayList<>(freq.values());
        Collections.sort(list, Collections.reverseOrder());

        int pushes = 0;

        // Assign costs: first 8 -> 1 push, next 8 -> 2 pushes, ...
        for (int i = 0; i < list.size(); i++) {
            int cost = (i / 8) + 1;
            pushes += list.get(i) * cost;
        }

        return pushes;
    }
}