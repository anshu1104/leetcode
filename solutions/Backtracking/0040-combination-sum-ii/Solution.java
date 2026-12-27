class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        BT(temp, candidates, target, 0);
        return ans;
    }

    void BT(List<Integer> temp, int[] candidates, int target, int start) {

        int sum = 0;

        for (int a : temp) {
            sum = sum + a;
        }

        if (sum == target) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        if (sum > target) {
            return;
        }

        for (int i = start; i < candidates.length; i++) {

            // Skip duplicates
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            temp.add(candidates[i]);

            BT(temp, candidates, target, i + 1);

            temp.remove(temp.size() - 1);
        }
    }
}
