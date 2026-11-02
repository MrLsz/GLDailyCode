# Leetcode-876-链表的中间结点

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [链表的中间结点](https://leetcode.cn/problems/middle-of-the-linked-list/) |
| 类别 | 链表 · 快慢指针 |
| 关联题目 | #141 环形链表、#142 环形链表 II、#234 回文链表 |

---

## 题目描述

给你单链表的头结点 `head`，请你找出并返回链表的中间结点。如果有两个中间结点，则返回第二个中间结点。

示例：

```
输入：head = [1,2,3,4,5]
输出：[3,4,5]
解释：链表只有一个中间结点，值为 3。
```

```
输入：head = [1,2,3,4,5,6]
输出：[4,5,6]
解释：该链表有两个中间结点，值分别为 3 和 4，返回第二个结点。
```

约束：

- 链表的结点数范围是 `[1, 100]`
- `1 <= Node.val <= 100`

## 解题思路

求链表中间结点，最经典的做法是**快慢指针**：慢指针 `slow` 每次走 1 步，快指针 `fast` 每次走 2 步。当 `fast` 走到链表末尾时，`slow` 恰好停在中间位置。

具体地：

1. 两个指针都从 `head` 出发；
2. 循环条件 `fast != null && fast.next != null`，每次 `fast` 走两步、`slow` 走一步；
3. 当 `fast` 为 `null` 或 `fast.next` 为 `null` 时循环结束，此时 `slow` 就是中间结点，直接返回。

为什么「有偶数个结点时返回第二个中间结点」？因为快指针一次走两步，对于偶数长度的链表，快指针会「跨过」最后一个结点走到 `null`，此时慢指针正好落在「第二个中间结点」上。以 `[1,2,3,4,5,6]` 为例：

```text
初始:  slow=1, fast=1
第1步: slow=2, fast=3
第2步: slow=3, fast=5
第3步: slow=4, fast=null(6.next)   ← 循环结束，slow=4 是第二个中间结点
```

对于奇数长度 `[1,2,3,4,5]`：

```text
初始:  slow=1, fast=1
第1步: slow=2, fast=3
第2步: slow=3, fast=5
第3步判断: fast.next=null，退出    ← slow=3 是唯一中间结点
```

复杂度：时间 O(n)（快指针走完整条链表）；空间 O(1)。

## 代码实现

```java
package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_876 {
    public ListNode middleNode(ListNode head) {
        if (head == null) {
            return null;
        }

        ListNode fastNode = head;
        ListNode slowNode = head;
        while(fastNode != null && fastNode.next != null) {
            fastNode = fastNode.next.next;
            slowNode = slowNode.next;
        }

        return slowNode;
    }
}
```

## 关键点

1. **快慢指针速度差 2 倍**：`fast` 走两步、`slow` 走一步，`fast` 到末尾时 `slow` 正好在一半的位置，这是求中点（以及判环）的核心套路。
2. **循环条件 `fast != null && fast.next != null`**：两层判空保证 `fast.next.next` 不会空指针，同时这个条件天然实现了「偶数返回第二个中点」——当 `fast` 走到 `null`（偶数）或 `fast.next` 为 `null`（奇数）时停止，`slow` 位置正好符合题意。
3. **两个指针同起点出发**：`fastNode = slowNode = head`，进入循环后再走，比错位起步（`slow=head, fast=head.next`）更简洁，也不容易在边界上出错。
4. **空链表返回 `null`**：`head == null` 提前返回，虽然题目约束结点数 ≥ 1，但防御性判断更健壮。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #141 | 环形链表 | 同为快慢指针，本题用于找中点，判环题利用「快慢必相遇」检测环 |
| #142 | 环形链表 II | 快慢指针两阶段：先相遇判环、再找环入口，是快慢指针的进阶用法 |
| #234 | 回文链表 | 用快慢指针找中点后，再反转后半段比对，是本题的典型应用场景 |
