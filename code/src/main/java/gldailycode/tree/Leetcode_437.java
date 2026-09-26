package gldailycode.tree;

import java.util.HashMap;
import java.util.Map;

import gldailycode.common.TreeNode;

public class Leetcode_437 {
    public int pathSum(TreeNode root, int targetSum) {
        // 前缀和 -> 出现次数；先放入 (0, 1)，表示「从根到当前节点的整段路径和」恰好等于 targetSum 的情况
        Map<Long, Integer> prefixSumCount = new HashMap<>();
        prefixSumCount.put(0L, 1);

        return dfs(root, 0L, targetSum, prefixSumCount);
    }

    private int dfs(TreeNode node, long currentSum, int targetSum, Map<Long, Integer> prefixSumCount) {
        if (node == null) {
            return 0;
        }

        currentSum += node.val;
        // 若存在前缀和 currentSum - targetSum，说明「当前节点到某个祖先」这段路径和等于 targetSum
        int count = prefixSumCount.getOrDefault(currentSum - targetSum, 0);
        prefixSumCount.put(currentSum, prefixSumCount.getOrDefault(currentSum, 0) + 1);

        count += dfs(node.left, currentSum, targetSum, prefixSumCount);
        count += dfs(node.right, currentSum, targetSum, prefixSumCount);

        // 回溯：离开当前节点，撤销它对前缀和的贡献，避免污染兄弟分支
        prefixSumCount.put(currentSum, prefixSumCount.get(currentSum) - 1);
        return count;
    }
}
