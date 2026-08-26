# LeetCode 2 - Add Two Numbers（两数相加）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | https://leetcode.cn/problems/add-two-numbers/ |
| 类别 | 链表 · 模拟 |
| 关联题目 | #445 两数相加 II, #67 二进制求和, #415 字符串相加 |

---

## 题目描述

给你两个**非空**的链表，表示两个非负的整数。它们每位数字都是按照**逆序**的方式存储的，并且每个节点只能存储**一位**数字。

请你将两个数相加，并以相同形式返回一个表示和的链表。

你可以假设除了数字 0 之外，这两个数都不会以 0 开头。

### 示例

```
输入：l1 = [2,4,3], l2 = [5,6,4]
输出：[7,0,8]
解释：342 + 465 = 807

输入：l1 = [0], l2 = [0]
输出：[0]

输入：l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
输出：[8,9,9,9,0,0,0,1]
```

### 约束

- 每个链表中的节点数在范围 `[1, 100]` 内
- `0 <= Node.val <= 9`
- 题目数据保证列表表示的数字不含前导零

---

## 解题思路

### 核心思想：模拟竖式加法，维护进位 carry

链表是**逆序存储**（个位在头节点），这恰好符合加法「从低位到高位」的运算顺序，所以可以**从链表头开始逐位相加**，无需反转或补对齐。

```
遍历两个链表（任一非空，或仍有进位）:
  x = l1 当前位（空则补 0）
  y = l2 当前位（空则补 0）
  sum = x + y + carry
  carry = sum / 10        // 进位
  当前位 = sum % 10       // 建新节点接入结果链表
  l1、l2 后移
循环结束若 carry > 0，追加一个节点
```

三个关键点：

1. **进位 carry**：`sum = x + y + carry`，当前位取 `sum % 10`，进位取 `sum / 10`
2. **虚拟头节点（dummy）**：结果链表用 `dummy` 统一处理头节点，最后返回 `dummy.next`
3. **长度不等补 0**：短的链表走完后，对应位当作 0 参与运算

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(max(m, n)) — 同时遍历两个链表 |
| 空间 | O(max(m, n)) — 结果链表本身占用的节点（不含额外字符串等中间态） |

---

## 代码实现

### 方法一：直接逐位相加（标准解法）

```java
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);   // 虚拟头节点
        ListNode cur = dummy;
        int carry = 0;

        // 任一链表非空 或 仍有进位，就继续
        while (l1 != null || l2 != null || carry != 0) {
            int x = (l1 != null) ? l1.val : 0;   // 空位补 0
            int y = (l2 != null) ? l2.val : 0;

            int sum = x + y + carry;
            carry = sum / 10;                    // 进位
            cur.next = new ListNode(sum % 10);   // 当前位
            cur = cur.next;

            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        return dummy.next;
    }
}
```

**写法要点**：
- `while (l1 != null || l2 != null || carry != 0)` 把「最后进位」也纳入循环条件，避免循环后再补一次最高位节点
- 三元表达式 `(l1 != null) ? l1.val : 0` 优雅处理「长度不等补 0」
- `carry` 只有 0 或 1（因为 `9 + 9 + 1 = 19`，最大进位 1），无需用除法之外的复杂判断

### 方法二：先转字符串再相加（仓库现有实现）

仓库中 `Leetcode_2.java` 的现有写法：先把两个链表逐位拼进 `StringBuilder`（短者补 `'0'` 对齐），再按字符串逐位相加。逻辑正确，但多了一次「链表 → 字符串」的中间转换。

```java
import gldailycode.common.ListNode;

public class Leetcode_2 {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        StringBuilder firstStringBuilder = new StringBuilder();
        StringBuilder secondStringBuilder = new StringBuilder();

        ListNode node1 = l1;
        ListNode node2 = l2;
        while (node1 != null || node2 != null) {
            if (node1 != null) {
                firstStringBuilder.append(node1.val);
                node1 = node1.next;
            } else {
                firstStringBuilder.append('0');   // 短的补 0 对齐
            }

            if (node2 != null) {
                secondStringBuilder.append(node2.val);
                node2 = node2.next;
            } else {
                secondStringBuilder.append('0');
            }
        }

        int remainedValue = 0;   // 进位
        ListNode headNode = new ListNode(0);
        ListNode node = headNode;

        for (int index = 0; index < firstStringBuilder.length(); index++) {
            int num1 = firstStringBuilder.charAt(index) - '0';
            int num2 = secondStringBuilder.charAt(index) - '0';
            int totalCount = num1 + num2 + remainedValue;
            remainedValue = totalCount / 10;
            node.next = new ListNode(totalCount % 10);
            node = node.next;
        }

        if (remainedValue > 0) {   // 最高位进位
            node.next = new ListNode(remainedValue);
        }

        return headNode.next;
    }
}
```

**两种写法对比**：

| 维度 | 方法一（逐位相加） | 方法二（先转字符串） |
|------|------|------|
| 中间态 | 无，直接建结果链表 | 两个 StringBuilder 存字符串 |
| 时间 | O(max(m,n)) | O(max(m,n))，但多一次字符串扫描 |
| 空间 | O(max(m,n)) | O(max(m,n)) + 额外的字符串空间 |
| 可读性 | 更贴近「竖式加法」本质 | 思路稍绕（对齐 → 转换 → 相加） |

> 方法二把「链表 → 字符串 → 逐位解析」做了两遍转换，方法一省掉了这一步，常数更小、更直观，是本题的推荐写法。

---

## 关键点总结

1. **逆序存储是天然优势**：个位在头节点，正好契合「低位到高位」的加法顺序，直接从头加到尾即可
2. **进位 carry 是核心**：`sum = x + y + carry`，当前位 `sum % 10`、进位 `sum / 10`；最大进位只有 1
3. **dummy 虚拟头节点**：统一结果链表头节点处理，最后返回 `dummy.next`
4. **长度不等补 0**：短链表走完后对应位按 0 参与运算，避免两段遍历
5. **循环条件带上 carry**：`|| carry != 0` 把最高位进位一并处理，无需循环后再单独判断

---

## 延伸思考

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #445 | 两数相加 II | 链表**正序**存储，需先反转（或用栈）再相加 |
| #67 | 二进制求和 | 十进制进位改二进制，字符串模拟 |
| #415 | 字符串相加 | 链表改字符串，同样的逐位相加 + 进位 |
