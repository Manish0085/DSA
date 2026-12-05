package Backtracking;

public class TargetSum {

    public int findTargetSumWays(int[] nums, int target) {
        int[] ans = new int[1];
        dfs(nums, target, 0, 0, ans);
        return ans[0];
    }

    public void dfs(int[] nums, int target, int idx, int sum, int[] ans) {
        if (idx == nums.length) {
            if (target == sum) {
                ans[0]++;
            }
            return;
        }

        dfs(nums, target, idx+1, sum+nums[idx], ans);
        dfs(nums, target, idx+1, sum-nums[idx],  ans);
    }
}
