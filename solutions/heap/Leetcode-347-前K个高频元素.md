# Leetcode-347-前 K 个高频元素

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [前 K 个高频元素](https://leetcode.cn/problems/top-k-frequent-elements/) |
| 类别 | 堆 / Top K |
| 关联题目 | #215 数组中的第K个最大元素、#451 根据字符出现频率排序、#692 前K个高频单词 |

---

## 题目描述

给你一个整数数组 `nums` 和一个整数 `k`，请你返回其中出现频率前 `k` 高的元素。你可以按任意顺序返回答案。

示例：

```
输入: nums = [1,1,1,2,2,3], k = 2
输出: [1,2]
```

```
输入: nums = [1], k = 1
输出: [1]
```

约束：

- `1 <= nums.length <= 10^5`
- `k` 的取值范围是 `[1, 数组中不相同的元素的个数]`
- 题目数据保证答案唯一，换句话说，数组中前 `k` 个高频元素的集合是唯一的

## 解题思路

这是 #215「第 K 大元素」的升级版：#215 是直接对元素本身取 Top K，这题要先统计每个元素的出现次数，再对「频率」取 Top K。所以整道题分成两步：

1. **统计频率**：用一个 `HashMap` 遍历数组，`key` 是元素值、`value` 是出现次数，`getOrDefault` 累加即可。
2. **取频率前 k 高**：维护一个大小为 `k` 的**小顶堆**，堆里存的是 `[元素值, 频率]` 这样的二元组，按频率排序。

小顶堆的取舍逻辑和 #215 完全一致，只是「比较的指标」从元素值换成了频率：

- 堆没满（`size < k`）就直接入堆；
- 堆满了，就拿新元素的频率和堆顶（当前堆里频率最低的那个）比：新频率更大，说明堆顶是「前 k 高里最该淘汰的」，弹出堆顶、把新元素塞进去；新频率更小，直接丢弃。

遍历完所有键值对后，堆里剩下的就是频率前 k 高的元素。因为题目允许任意顺序返回，直接逐个 `poll` 出来取元素值即可，不用管顺序。

为什么用小顶堆？和 #215 一个道理：要淘汰的是「频率不够高」的元素，堆顶正好是堆里频率最低的，是天然的淘汰候选。要找「前 k 大」，就得用小顶堆守住那个「门槛」。

复杂度：时间 O(n log k)（统计频率 O(n)，堆操作每个元素 O(log k)，最坏 n 个不同元素入堆）；空间 O(n)（哈希表最多 n 个键值对，堆 O(k)）。

## 代码实现

```java
package gldailycode.array;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Leetcode_347 {
// 给你一个整数数组 nums 和一个整数 k ，请你返回其中出现频率前 k 高的元素。你可以按 任意顺序 返回答案。
// 示例 1：
// 输入：nums = [1,1,1,2,2,3], k = 2
// 输出：[1,2]

    public int[] topKFrequent(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return null;
        }

        HashMap<Integer, Integer> dataMap = new HashMap<>();
        for (int index = 0; index < nums.length; index++) {
            dataMap.put(nums[index], dataMap.getOrDefault(nums[index],  0) + 1);
        }

        PriorityQueue<int[]> priorityQueue = new PriorityQueue<>(new Comparator<int[]>() {
            public int compare(int[] a, int[] b) {
                return a[1] - b[1];
            }
        });


        for (Map.Entry<Integer, Integer> entry : dataMap.entrySet()) {
            if (priorityQueue.size() < k) {
                priorityQueue.offer(new int[]{entry.getKey(), entry.getValue()});
            } else {
                if (priorityQueue.peek()[1] < entry.getValue()) {
                    priorityQueue.poll();
                    priorityQueue.offer(new int[]{entry.getKey(), entry.getValue()});
                }
            }
        }

        int[] resultArray = new int[k];
        int priorityQueueSize = priorityQueue.size();
        for (int index = 0; index < k && index < priorityQueueSize; index++) {
            resultArray[index] = priorityQueue.poll()[0];
        }

        return resultArray;
    }
}
```

## 关键点

1. **堆里存二元组 `[元素值, 频率]`，Comparator 按频率比**：这是和 #215 最核心的差别——比较指标从「元素本身」换成「频率」，堆元素也因此从单个 `int` 变成 `int[]`。
2. **小顶堆守「频率门槛」**：堆顶是当前堆里频率最低的元素，新元素频率更高才替换堆顶，正好筛出前 k 高。
3. **`peek()[1]` 是堆顶频率**：`peek()` 取堆顶二元组，下标 `1` 是频率、下标 `0` 是元素值，别取反了。
4. **先统计再入堆，两步不能合并**：必须先把所有元素频率统计完整，才能开始比较频率。边遍历边维护堆会拿不到最终频率，导致误判。
5. **结果顺序无所谓**：题目明确允许任意顺序，直接 `poll` 取元素值即可，省去排序。`poll()` 出来的是 `int[]`，取 `[0]` 才是元素值。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #215 | 数组中的第K个最大元素 | 直接对元素取 Top K，本题先统计频率再取 Top K，是它的堆用法扩展 |
| #451 | 根据字符出现频率排序 | 同款「先统计频率」，但要求按频率降序输出完整序列，不是只取前 k |
| #692 | 前K个高频单词 | 频率相同还要按字典序，堆的 Comparator 需要额外处理并列情况 |
