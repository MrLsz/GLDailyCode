# Leetcode-203-移除链表元素

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [移除链表元素](https://leetcode.cn/problems/remove-linked-list-elements/) |
| 类别 | 链表 |
| 关联题目 | #19 删除链表的倒数第N个结点、#82 删除排序链表中的重复元素II、#83 删除排序链表中的重复元素 |

---

## 题目描述

给你一个链表的头节点 `head` 和一个整数 `val`，请你删除链表中所有满足 `Node.val == val` 的节点，并返回新的头节点。

示例：

```
输入：head = [1,2,6,3,4,5,6], val = 6
输出：[1,2,3,4,5]
```

```
输入：head = [], val = 1
输出：[]
```

```
输入：head = [7,7,7,7], val = 7
输出：[]
```

约束：

- 列表中的节点数目在范围 `[0, 10^4]` 内
- `1 <= Node.val <= 50`
- `0 <= val <= 50`

## 解题思路

要删除的节点可能是**头节点本身**（如 `[7,7,7]` 删 7），而删除链表节点通常需要操作「前一个节点」的 `next` 指针——头节点没有前驱，是唯一的麻烦。解法是引入一个**哑节点**：

- 新建 `newHeadNode`，让它的 `next` 指向 `head`，相当于给链表「前面补一个虚拟头」；
- 于是「删头节点」和「删中间节点」统一成同一件事：**删除 `curNode.next`**；
- `curNode` 从哑节点出发，检查 `curNode.next.val` 是否等于 `val`，是则跳过它，否则前进一步。

以 `[1,2,6,3,4,5,6]` 删 `6` 为例：

```text
哑节点 → 1 → 2 → 6 → 3 → 4 → 5 → 6
curNode 在 2 时：next 是 6，命中 → next 指向 3（删除 6），curNode 不动
curNode 在 5 时：next 是 6，命中 → next 指向 null（删除 6），curNode 不动
返回哑节点.next = [1,2,3,4,5]
```

复杂度：时间 O(n)（每个节点最多访问一次）；空间 O(1)（只多一个哑节点，原地修改）。

## 代码实现

```java
package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_203 {
    public ListNode removeElements(ListNode head, int val) {
        if (head == null) {
            return null;
        }

        ListNode newHeadNode = new ListNode();
        newHeadNode.next = head;

        ListNode curNode = newHeadNode;
        while (curNode != null && curNode.next != null) {
            if (curNode.next.val == val) {
                curNode.next = curNode.next.next;
            } else {
                curNode = curNode.next;
            }
        }

        return newHeadNode.next;
    }
}
```

## 关键点

1. **哑节点统一「删头」与「删中间」**：`newHeadNode.next = head` 后，删除任何节点都变成「删除 `curNode.next`」，不再需要为头节点写单独的特判分支。

2. **命中后 `curNode` 不前进**：`curNode.next = curNode.next.next` 删掉一个节点后，新的 `curNode.next` 可能仍等于 `val`（如 `7→7→7`），所以 `curNode` 保持不动，下一轮继续检查，才能连续删干净。

3. **返回 `newHeadNode.next` 而不是 `head`**：头节点本身可能已被删（`[7,7,7]` 删 7 时 `head` 早被跳过），真正的链表头永远是哑节点的 `next`。

4. **`while (curNode != null && curNode.next != null)`**：`curNode.next != null` 是核心边界（保证 `curNode.next.val` 不空指针）；`curNode != null` 在这里是冗余但无害的防御——因为 `curNode` 只会「停住」或「前进一步」，且前进时 `next` 已确认非空，不会走到 `null`。

5. **空链表直接返回**：`head == null` 时提前返回 `null`，避免后续对 `head` 做任何解引用。这个特判不能省。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #19 | 删除链表的倒数第N个结点 | 同用哑节点，但目标节点靠「快慢指针」定位，而非按值匹配 |
| #82 | 删除排序链表中的重复元素II | 删除「所有重复出现的节点」（含首个），比本题多一层「值是否重复出现」的判断 |
| #83 | 删除排序链表中的重复元素 | 同为链表删除，但删「相邻重复且保留一个」，比较对象是 `curNode` 与 `next` 的值 |
