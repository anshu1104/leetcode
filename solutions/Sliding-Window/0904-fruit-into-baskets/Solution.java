class Solution {
    public int totalFruit(int[] fruits) {

        HashMap<Integer, Integer> ans = new HashMap<>();

        int left = 0;
        int max = 0;

        for (int i = 0; i < fruits.length; i++) {

            ans.put(fruits[i], ans.getOrDefault(fruits[i], 0) + 1);

            while (ans.size() > 2) {

                ans.put(fruits[left], ans.get(fruits[left]) - 1);

                if (ans.get(fruits[left]) == 0) {
                    ans.remove(fruits[left]);
                }
                left++;
            }

            max = Math.max(max, i - left + 1);
        }

        return max;
    }
}