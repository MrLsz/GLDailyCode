# Leetcode-83-删除排序链表中的重复元素

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [删除排序链表中的重复元素](https://leetcode.cn/problems/remove-duplicates-from-sorted-list/) |
| 类别 | 链表 |
| 关联题目 | #82 删除排序链表中的重复元素 II、#26 删除有序数组中的重复项、#203 移除链表元素 |

---

## 题目描述

给定一个已排序的链表的头 `head`，删除所有重复的元素，使每个元素只出现一次。返回已排序的链表。

示例：

```
输入：head = [1,1,2]
输出：[1,2]
```

```
输入：head = [1,1,2,3,3]
输出：[1,2,3]
```

约束：

- 链表中节点数目在范围 `[0, 300]` 内
- `-100 <= Node.val <= 100`
- 题目数据保证链表已经按**非递减顺序**排列

## 解题思路

链表已经排好序，所以**重复元素一定是相邻的**。要做的就是在遍历时，遇到「当前节点的下一个节点值等于当前节点值」就跳过（删除）下一个节点，直到下一个节点值不同为止。

用一个指针 `currentNode` 从头开始遍历：

1. 内层 `while`：只要 `currentNode.next != null` 且 `currentNode.next.val == currentNode.val`，就把 `currentNode.next` 指向 `currentNode.next.next`，即跳过这个重复节点；
2. 内层循环结束后，当前节点和它的下一个节点值一定不同（或下一个为 `null`），于是 `currentNode = currentNode.next` 前进一步，继续处理下一段；
3. 直到 `currentNode` 走到 `null`，返回 `head`。

关键点在于：内层 `while` 每次跳过一个重复节点，能连续处理 `1,1,1,2` 这种多个连续重复的情况——它会一直把重复的 `1` 全部跳掉，直到 `next` 指向 `2` 为止。

以 `[1,1,2,3,3]` 为例：

```text
currentNode = 1(第一个)：next 是 1，值相等 → 跳过，next 指向 2；此时 next.val=2 != 1，内层结束
currentNode = 2：next 是 3，值不等，直接前进一步
currentNode = 3(第一个)：next 是 3，值相等 → 跳过，next 指向 null，内层结束
currentNode = null：外层循环结束
返回 head = [1,2,3]
```

复杂度：时间 O(n)（每个节点最多访问一次）；空间 O(1)（只用常数个指针，原地修改）。

## 代码实现

```java
package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_83 {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode currentNode = head;
        while(currentNode != null) {
           while(currentNode.next != null && currentNode.next.val == currentNode.val) {
                 currentNode.next = currentNode.next.next;
            }

            currentNode = currentNode.next;
        }
        
        return head;
    }
}
```

## 关键点

1. **排序链表重复必相邻**：这是本题的前提，也是「只比较相邻节点」能去重的根本原因。无序链表这样做会漏删。
2. **内层 `while` 处理连续多个重复**：一次只跳一个 `next`，循环会连续跳过所有值相等的节点，直到 `next` 为 `null` 或值不同，能正确处理 `1,1,1,2` 这种三段以上重复。
3. **判断条件先判 `currentNode.next != null`**：短路求值保证 `currentNode.next.val` 不会空指针。顺序不能颠倒。
4. **比较 `next.val` 而非自己**：删除「下一个」重复节点，所以拿 `currentNode.next.val` 和 `currentNode.val` 比，相等就删掉 `next`，指针保持不变继续比下一个。
5. **返回 `head` 而非 `currentNode`**：`currentNode` 遍历完指向 `null`，真正的链表头是 `head`（头节点本身不会被删，因为删除的是 `next`）。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #82 | 删除排序链表中的重复元素 II | 更严格：删除「所有重复出现的节点」（连首个也删），需要额外处理头节点 |
| #26 | 删除有序数组中的重复项 | 同为「有序序列去重」，本题是数组版，用双指针原地覆盖 |
| #203 | 移除链表元素 | 同属链表删除，但按「值等于给定 target」删，需处理头节点可能被删的情况 |
