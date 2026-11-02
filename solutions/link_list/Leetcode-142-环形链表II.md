# Leetcode-142-环形链表 II

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [环形链表 II](https://leetcode.cn/problems/linked-list-cycle-ii/) |
| 类别 | 链表 · 快慢指针 |
| 关联题目 | #141 环形链表、#287 寻找重复数、#202 快乐数 |

---

## 题目描述

给定一个链表的头节点 `head`，返回链表开始入环的第一个节点。如果链表无环，则返回 `null`。

不允许修改链表。

示例：

```
输入：head = [3,2,0,-4]，环的入口是索引 1 的节点（pos = 1）
输出：返回索引为 1 的链表节点
解释：链表中有一个环，其尾部连接到第二个节点。
```

```
输入：head = [1,2]，环的入口是索引 0 的节点（pos = 0）
输出：返回索引为 0 的链表节点
```

```
输入：head = [1]，pos = -1（无环）
输出：null
```

约束：

- 链表中节点的数目范围是 `[0, 10^4]`
- `-10^5 <= Node.val <= 10^5`
- `pos` 的值为 `-1` 或者链表中的一个有效索引

## 解题思路

这是 #141 环形链表的进阶：不仅要判断有没有环，还要找到**环的入口节点**。用快慢指针（Floyd 判圈算法）分两步完成。

**第一步：判断是否有环，并找到相遇点。**

慢指针 `slow` 每次走 1 步，快指针 `fast` 每次走 2 步。若 `fast` 走到 `null` 说明无环，返回 `null`；若两指针相遇，说明有环，记录相遇点。

**第二步：从相遇点和头节点同时出发，再次相遇处就是环入口。**

关键结论（可用数学证明）：假设环入口距离头节点 `a` 步，相遇点距离环入口 `b` 步，环剩余部分长 `c` 步。相遇时：

- `slow` 走了 `a + b` 步；
- `fast` 走了 `a + b + n*(b + c)` 步（多绕了 n 圈）；
- 又因为 `fast` 速度是 `slow` 的 2 倍，`fast` 走的距离是 `slow` 的 2 倍，即 `a + b + n*(b+c) = 2*(a+b)`，化简得 `a = (n-1)*(b+c) + c`。

这个式子说明：**从头节点出发走 `a` 步，和从相遇点出发走 `c` 步（再绕若干整圈）会到达同一个点——正是环入口**。所以让一个指针回到 `head`、另一个停在相遇点，两者同步每次走 1 步，再次相遇的位置就是环入口。

以 `[3,2,0,-4]`（环入口是 2）为例：

```text
3 → 2 → 0 → -4
    ↑_________|
```

`slow`、`fast` 相遇在 `-4`（相遇点），此时让 `findNode` 回到 `head`（3），`fastNode` 留在 `-4`：

```text
findNode=3, fastNode=-4  → 各自走 1 步
findNode=2, fastNode=2   → 相遇，返回节点 2（环入口）
```

复杂度：时间 O(n)（第一步最多 n 步，第二步最多 n 步）；空间 O(1)。

## 代码实现

```java
package gldailycode.link_list;

import gldailycode.common.ListNode;

public class Leetcode_142 {
    public ListNode detectCycle(ListNode head) {
        ListNode fastNode = head;
        ListNode slowNode = head;
        boolean isFind = false;
        while (fastNode != null && fastNode.next != null) {
            fastNode = fastNode.next.next;
            slowNode = slowNode.next;

            if (fastNode == slowNode) {
                isFind = true;
                break;
            }
        }

        if (!isFind) {
            return null;
        }

        ListNode findNode = head;
        while (findNode != fastNode) {
            findNode = findNode.next;
            fastNode = fastNode.next;
        }

        return findNode;

    }
}
```

## 关键点

1. **两阶段结构**：先快慢指针判环、找相遇点；再「head + 相遇点」同步走找入口。第二阶段是本题相对 #141 的核心增量。
2. **相遇点回 head 的数学依据**：`a = (n-1)*(b+c) + c`，即「head 到入口」和「相遇点到入口」等价（相差整数圈），所以两个指针同步走必在入口相遇。
3. **第二阶段两个指针都走 1 步**：`findNode` 和 `fastNode` 必须同步（都是 `.next`），速度相同才能在入口相遇。注意这里 `fastNode` 不再走 2 步。
4. **`isFind` 标志区分「无环」和「相遇」**：`while` 结束后用 `isFind` 判断是「fast 走到头（无环）」还是「相遇 break（有环）」，避免误把「fast 为空」当成相遇点。
5. **判环循环条件 `fastNode != null && fastNode.next != null`**：保证 `fastNode.next.next` 不空指针。快慢指针都从 `head` 出发，进入循环再走。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #141 | 环形链表 | 只判断是否有环（第一阶段），本题进一步找环入口（第二阶段） |
| #287 | 寻找重复数 | 同为 Floyd 判圈思想，但应用于「数组当作链表」的场景，找重复元素 |
| #202 | 快乐数 | 快慢指针检测「隐式环」，若出现循环则不是快乐数 |
