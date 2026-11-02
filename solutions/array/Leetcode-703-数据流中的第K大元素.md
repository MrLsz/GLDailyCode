# LeetCode 703 — 数据流中的第 K 大元素

## 题目链接

<https://leetcode.cn/problems/kth-largest-element-in-a-stream/>

## 题目描述

设计一个类 `KthLargest`，用于在数据流中持续返回第 K 大元素：

- 构造器 `KthLargest(int k, int[] nums)`：用初始数组 `nums` 和整数 `k` 初始化。
- `int add(int val)`：把 `val` 插入数据流，返回当前数据流中的第 K 大元素。

## 解题思路

维护一个**大小为 k 的小顶堆**（Java 的 `PriorityQueue` 默认就是最小堆），堆顶始终是「第 K 大元素」：

- 构造时把 `nums` 逐个 `add` 进堆；
- 每次 `add(val)`：先 `offer(val)` 入堆，若堆大小超过 k 就 `poll()` 掉堆顶（当前最小的那个），这样堆里始终只保留「最大的 k 个数」；
- 返回 `peek()`（堆顶），即这 k 个数里的最小值 = 全局第 K 大。

小顶堆让「最小的那一个」沉在堆顶，一旦超过 k 个就把最小的挤出去，留下的正好是最大的 k 个。

## 代码

```java
package gldailycode.array;

import java.util.PriorityQueue;

public class Leetcode_703 {
     
}


class KthLargest {

    private int k;
    private PriorityQueue<Integer> queue;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        queue = new PriorityQueue<>(k);

        for (int index = 0; index < nums.length; index++) {
            add(nums[index]);
        }
    }
    
    public int add(int val) {
        queue.offer(val);

        if (queue.size() > k) {
            queue.poll();
        }

        return queue.peek();
    }
}
```

> 说明：`Leetcode_703` 是空占位类（让文件名对应题号），实际实现是 `KthLargest`（对应 LeetCode 要求的类名）。

## 关键点

- `PriorityQueue` 默认小顶堆，`peek()` 取最小、`poll()` 弹最小，正合适「保留最大的 k 个」。
- 核心是「超 k 就弹堆顶」：`offer` 后若 `size > k` 就 `poll()`，保证堆里始终只有 k 个元素，堆顶即第 K 大。
- 构造时复用 `add` 方法逐个插入，逻辑统一，不必单独写初始化逻辑。
- 复杂度：每次 `add` 的堆操作为 O(log k)，堆空间 O(k)。
