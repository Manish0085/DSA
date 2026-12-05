package Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PartitionEqualSubsetSum {


//    public boolean canPartition(int[] nums) {
//        int total = 0;
//
//        for (int num: nums)
//            total += num;
//        if (total % 2 == 1)
//            return false;
//
//        int[] dp = new int[nums.length];
//        Arrays.fill(dp, -1);
//        return dfs(nums, 0, total/2, 0, dp);
//
////        return false;
//    }
//
//    public boolean dfs(int[] nums, int idx, int total, int currSum, int[] dp) {
//
//        if (currSum == total)
//            return true;
//
//        if (idx == nums.length || currSum > total)
//            return false;
//
//        if (dp[idx] != -1)
//            return dp[idx] == 1;
//
//
//        dp[idx] = dfs2(nums, idx+1, total, currSum + nums[idx]) ||
//                dfs2(nums, idx+1, total, currSum)? 1: 0;
//
//        return dp[idx] == 1;
//    }


    public boolean canPartition2(int[] nums) {
        int total = 0;

        for (int num: nums)
            total += num;
        if (total % 2 == 1)
            return false;

        return dfs2(nums, 0, total/2, 0);

//        return false;
    }

    public boolean dfs2(int[] nums, int idx, int total, int currSum) {

        if (currSum == total)
            return true;

        if (idx == nums.length || currSum > total)
            return false;

        return dfs2(nums, idx+1, total, currSum + nums[idx]) ||
            dfs2(nums, idx+1, total, currSum);

    }

    public boolean canPartition1(int[] nums) {
        int total = 0;

        for (int num: nums)
            total += num;
        if (total % 2 == 1)
            return false;

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        dfs1(nums, 0, list, ans);

        int target = total/2;
        for (List<Integer> subset: ans) {
            int sum = 0;
            for (int num: subset)
                sum += num;

            if (sum == target)
                return true;
        }

        return false;
    }



    public void dfs1(int[] nums, int idx, List<Integer> list, List<List<Integer>> ans) {
        if (idx == nums.length) {
            if (list.size() < nums.length)
                ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[idx]);
        dfs1(nums, idx+1, list, ans);

        list.remove(list.size()-1);
        dfs1(nums, idx+1, list, ans);
    }
}
