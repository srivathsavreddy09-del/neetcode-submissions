class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {

        List<List<Integer>> result = new ArrayList<>();

        solve(nums, 0, target, new ArrayList<>(), result);

        return result;
    }

    static void solve(int[] nums, int index, int target,
                      List<Integer> current,
                      List<List<Integer>> result) {

        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        if (index == nums.length || target < 0) {
            return;
        }

        current.add(nums[index]);

        solve(nums, index, target - nums[index], current, result);

        current.remove(current.size() - 1);

        solve(nums, index + 1, target, current, result);
    }
}