package Backtracking;

import java.util.ArrayList;
import java.util.List;

public class CombinationSumIII {

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        dfs(k, n, 1 ,ans, list);
        return ans;
    }

    public void dfs(int k, int target, int idx, List<List<Integer>> ans, List<Integer> list) {
        if (target == 0 && list.size() == k) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if (target < 0 || list.size() > k || idx > 9)  {
            return;
        }
        list.add(idx);
        dfs(k, target-idx, idx+1, ans, list);

        list.remove(list.size()-1);
        dfs(k, target, idx+1, ans, list);
    }
}
