# Leetcode-234-回文链表

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [回文链表](https://leetcode.cn/problems/palindrome-linked-list/) |
| 类别 | 双指针 |
| 关联题目 | #125 验证回文串、#344 反转字符串、#9 回文数 |

---

## 题目描述

给你一个单链表的头节点 `head`，请你判断该链表是否为回文链表。如果是，返回 `true`；否则，返回 `false`。

示例：

```
输入: head = [1,2,2,1]
输出: true
```

```
输入: head = [1,2]
输出: false
```

约束：

- 链表中节点数目在范围 `[1, 10^5]` 内
- `0 <= Node.val <= 9`

## 解题思路

回文判断的本质是「正着读和倒着读一样」，用首尾双指针相向扫描最直观：`begin` 从头、`end` 从尾，逐对比较，全程相等就是回文。

但链表有个天然短板——**不能按下标随机访问**，无法直接拿到「尾节点往前的第 k 个」。所以先把链表节点值依次抄进一个 `List`，转成可随机访问的数组形式，再套用首尾双指针这套老套路，问题就退化成了「回文数组判定」。

拿 `head = [1,2,2,1]` 举例：

```
dataList = [1, 2, 2, 1]
begin=0, end=3 → 1 == 1 → begin=1, end=2
begin=1, end=2 → 2 == 2 → begin=2, end=1
begin >= end 循环结束 → true
```

## 代码实现

```java
class Solution {
    public boolean isPalindrome(ListNode head) {
        if (head == null) {
            return false;
        }

        // 1. 链表不能随机访问，先把所有节点值抄进 List，转成可按下标读的数组形式
        List<Integer> dataList = new ArrayList<>();
        ListNode node = head;
        while (node != null) {
            dataList.add(node.val);
            node = node.next;
        }

        // 2. 首尾双指针相向扫描，比较两端是否相等
        int beginIndex = 0;
        int endIndex = dataList.size() - 1;
        while (beginIndex < endIndex) {
            if (dataList.get(beginIndex).equals(dataList.get(endIndex))) {
                beginIndex++;
                endIndex--;
            } else {
                return false;
            }
        }

        return true;
    }
}
```

复杂度：时间 O(n)，遍历链表一遍 + 双指针扫一遍；空间 O(n)，`List` 存下全部节点值。

## 关键点

1. **链表转 List 是前提**：链表没有 O(1) 的下标访问，直接做首尾比较会很别扭，先 `add` 进 `List` 拿到随机访问能力，后面的双指针逻辑就和「回文数组 / 回文串」一模一样了。
2. **`equals` 而不是 `==`**：`List<Integer>` 的 `get` 返回的是装箱后的 `Integer` 对象，`==` 比的是**引用**、依赖 JVM 的 -128~127 整数缓存。本题 `Node.val ∈ [0,9]` 恰好在缓存内所以 `==` 碰巧能用，但一旦值超出缓存范围就会误判，稳妥写法是 `.equals()` 做**值**比较。
3. **双指针循环条件 `beginIndex < endIndex`**：两个指针相向逼近，交叉时（`begin >= end`）说明所有位置都匹配过了，返回 `true`；中间只要有一对不等，立即 `false`，不用再往后看。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #125 | 验证回文串 | 字符串版首尾双指针，本题把链表转成 List 后复用同一套逻辑 |
| #344 | 反转字符串 | 首尾双指针交换的模板题 |
| #9 | 回文数 | 数值首尾比较，同类回文判定 |
