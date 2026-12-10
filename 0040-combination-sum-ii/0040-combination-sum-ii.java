class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(int[] c, int remain, int start, List<Integer> path, List<List<Integer>> res) {
        if (remain == 0) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < c.length; i++) {
            if (i > start && c[i] == c[i - 1]) continue; // skip duplicate at this level
            if (c[i] > remain) break;                    // sorted, so nothing later fits either
            path.add(c[i]);
            backtrack(c, remain - c[i], i + 1, path, res); // i + 1: each number used once
            path.remove(path.size() - 1);
        }
    }
}