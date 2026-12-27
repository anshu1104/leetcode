class Solution {

    List<List<Integer>> result = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        backtrack(candidates, target, 0);

        return result;
    }

    void backtrack(int[] arr, int remaining, int index) {

        // Base case
        if (remaining == 0) {
            result.add(new ArrayList<>(temp));
            return;
        }

        if (remaining < 0) {
            return;
        }

        // Loop
        for (int i = index; i < arr.length; i++) {

            // Choose
            temp.add(arr[i]);

            // Explore (same i because reuse is allowed)
            backtrack(arr, remaining - arr[i], i);

            // Undo
            temp.remove(temp.size() - 1);
        }
    }
}
