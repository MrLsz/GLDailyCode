# Leetcode-148-排序链表

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [排序链表](https://leetcode.cn/problems/sort-list/) |
| 类别 | 链表 · 归并排序 |
| 关联题目 | #21 合并两个有序链表、#876 链表的中间结点、#23 合并K个升序链表 |

---

## 题目描述

给你链表的头结点 `head`，请将其按**升序**排列并返回排序后的链表。

示例：

```
输入：head = [4,2,1,3]
输出：[1,2,3,4]
```

```
输入：head = [-1,5,3,4,0]
输出：[-1,0,3,4,5]
```

```
输入：head = []
输出：[]
```

约束：

- 链表中节点的数目在范围 `[0, 5 * 10^4]` 内
- `-10^5 <= Node.val <= 10^5`

进阶：你可以在 `O(n log n)` 时间复杂度和常数级空间复杂度下，对链表进行排序吗？

## 解题思路

链表不能像数组那样随机访问，但「拆分」和「合并」都只需要改指针，非常适合**归并排序**：

1. **找中点、拆两半**：快慢指针定位中点，把链表从中间断开成左右两段；
2. **递归排序**：对左右两段分别递归调用 `sortList`；
3. **合并**：把两个已经有序的链表归并成一个有序链表。

```
[4,2,1,3]
  └─ 拆成 [4,2] 和 [1,3]
       ├─ [4,2] 拆成 [4] 和 [2]，merge → [2,4]
       └─ [1,3] 拆成 [1] 和 [3]，merge → [1,3]
  └─ merge([2,4],[1,3]) → [1,2,3,4]
```

归并排序天然是 `O(n log n)`：递归 `log n` 层，每层合并总代价 `O(n)`。

复杂度：时间 O(n log n)；空间 O(log n)（递归栈深度，非进阶要求的 O(1) 常数空间——那需要自底向上迭代实现）。

## 代码实现

```java
package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_148 {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode fastNode = head.next;
        ListNode slowNode = head;
        while (fastNode != null && fastNode.next != null) {
            slowNode = slowNode.next;
            fastNode = fastNode.next.next;
        }

        ListNode midNode = slowNode.next;
        slowNode.next = null;

        ListNode leftNode = sortList(head);
        ListNode rightNode = sortList(midNode);

        return merge(leftNode, rightNode);
    }

    public ListNode merge(ListNode leftNode, ListNode rightNode) {
        ListNode headNode = new ListNode();
        ListNode curNode = headNode;
        while (leftNode != null && rightNode != null) {
            if (leftNode.val <= rightNode.val) {
                curNode.next = leftNode;
                leftNode = leftNode.next;
            } else {
                curNode.next = rightNode;
                rightNode = rightNode.next;
            }

            curNode = curNode.next;
        }

        curNode.next = (leftNode != null) ? leftNode : rightNode;
        return headNode.next;
    }
}
```

## 关键点

1. **`fastNode` 从 `head.next` 起步，`slowNode` 停在左半末尾**：若 `fastNode` 从 `head` 起步，`slowNode` 会停在中点偏右，导致拆分不均。从 `head.next` 起步，能让 `slowNode` 落在左半的最后一个节点，`slowNode.next` 正好是右半开头，再 `slowNode.next = null` 干净断开。

2. **`curNode` 在 merge 里必须前进**：接上一个节点后，务必 `curNode = curNode.next`，让 `curNode` 跟着走到链表尾部。若漏掉这一行，`curNode` 会永远停在哑节点上，`curNode.next` 被反复覆盖，最终只返回最后一个节点、其余全部丢失（这是本题最典型的坑）。

3. **断开中点用 `slowNode.next = null`**：不主动断开，左右两段会共享节点，递归下去形成环或重复元素，导致死循环/结果错误。

4. **递归出口 `head == null || head.next == null`**：空链表和单节点天然有序，直接返回，是归并到最底层的终止条件。

5. **空间是 O(log n) 而非 O(1)**：本题自顶向下递归要消耗 `log n` 层调用栈。进阶要求的「常数级空间」需要自底向上的迭代归并（按步长 1、2、4… 逐层合并），本实现未采用。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #21 | 合并两个有序链表 | 本题 `merge` 的基础：只做一次两路归并，不涉及拆分与递归 |
| #876 | 链表的中间结点 | 本题「快慢指针找中点」正是这一题的逻辑，多了一步「断开」 |
| #23 | 合并K个升序链表 | 归并思想扩展到 K 路，用分治两两合并或最小堆 |
