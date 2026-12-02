class Solution {
    public void combinationSumBackTrack(int[] nums, int n, int index, int target, List<Integer> currentList,
            List<List<Integer>> resultList) {
        if (target == 0) {
            resultList.add(new ArrayList<>(currentList));
            return;
        }
        if (target < 0) {
            return;
        }
        if (index >= n) {
            return;
        }
        for (int i = index; i < n; i++) {
            currentList.add(nums[i]);
            combinationSumBackTrack(candidates, n, i, target - nums[i], currentList, resultList);
            currentList.remove(currentList.size() - 1);
        }

    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> resultList = new ArrayList<>();
        List<Integer> currentList = new ArrayList<>();
        int n = candidates.length;
        combinationSumBackTrack(candidates, n, 0, target, currentList, resultList);
        return resultList;
    }
}