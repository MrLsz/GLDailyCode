# LeetCode 125 - Valid Palindrome（验证回文串）

> 验证回文串是双指针「相向而行」的经典变体——不是逐位比较原字符，而是先跳过非字母数字字符、统一大小写后再比较。掌握这道题，做 #680 验证回文串 II（允许删一个字符）、#234 回文链表就顺理成章。

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | https://leetcode.cn/problems/valid-palindrome/ |
| 类别 | 双指针 |
| 关联题目 | #680 Valid Palindrome II, #234 Palindrome Linked List, #9 Palindrome Number |

---

## 题目描述

给定一个字符串 `s`，验证它是否是回文串。判断时**只考虑字母和数字字符**，忽略大小写，空格、标点等非字母数字字符全部跳过。

```
示例 1:
输入: s = "A man, a plan, a canal: Panama"
输出: true
解释: "amanaplanacanalpanama" 是回文串

示例 2:
输入: s = "race a car"
输出: false
解释: "raceacar" 不是回文串

示例 3:
输入: s = " "
输出: true
解释: 移除非字母数字字符后是空串 ""，空串是回文串
```

约束：`1 <= s.length <= 2 * 10^5`，`s` 仅由可打印 ASCII 字符组成。

---

## 解题思路

双指针相向而行，但比较前要先「过滤」：

1. 左指针 `leftIndex` 从 0 向右，遇到非字母数字字符就跳过；
2. 右指针 `rightIndex` 从末尾向左，同样跳过非字母数字字符；
3. 两边都落到合法字符后，**统一转小写**再比较；
4. 相等则双双向中间移动继续，不等则立即返回 `false`。

跳过字符和比较字符都放在 `while (leftIndex < rightIndex)` 的外层循环里，天然覆盖「全被跳过」的边界——左右指针相遇或交错时循环结束，返回 `true`。

```text
s = "A man, a plan, a canal: Panama"

leftIndex 跳过空格/逗号，rightIndex 跳过冒号/空格，逐位比较
'A' vs 'a' → 转小写相等 → 移动
...直到两指针相遇，全部匹配 → true

s = "0P"
'0' vs 'P' → 不等 → false
```

### 复杂度分析

- **时间**：`O(N)`——每个字符最多被访问常数次（跳过或比较各一次）
- **空间**：`O(1)`——只用两个指针，不额外开数组

---

## 代码实现

```java
public boolean isPalindrome(String s) {
    int leftIndex = 0;
    int rightIndex = s.length() - 1;

    while (leftIndex < rightIndex) {
        // 跳过左指针遇到的非字母数字字符
        while (leftIndex < rightIndex && !isAlphanumeric(s.charAt(leftIndex))) {
            leftIndex++;
        }
        // 跳过右指针遇到的非字母数字字符
        while (leftIndex < rightIndex && !isAlphanumeric(s.charAt(rightIndex))) {
            rightIndex--;
        }

        // 统一转小写后比较，不等则不是回文
        if (Character.toLowerCase(s.charAt(leftIndex)) != Character.toLowerCase(s.charAt(rightIndex))) {
            return false;
        }
        leftIndex++;
        rightIndex--;
    }
    return true;
}

private boolean isAlphanumeric(char c) {
    return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
}
```

> **优化要点**：
> - `Character.toLowerCase` 取代手写的 `'a' + (c - 'A')` 大小写转换，一行搞定且更可读
> - 删掉开头的 `s.length() == 0` 返回 `false` 的特判——空串和纯空格/标点串都是有效回文，应返回 `true`（示例 3 就是这种情况），交给循环自然返回 `true` 即可
> - `isAlphanumeric` 抽成独立方法，跳过逻辑内层 while 复用，避免重复判断

---

## 关键点总结

1. **过滤与比较分开**：内层两个 `while` 只负责跳过非法字符，外层 `while` 只负责比较，职责清晰
2. **内层 `while` 必须带 `leftIndex < rightIndex`**：防止跳过时越界，例如 `".,"` 这种全非法串，跳到最后左右指针相遇就停
3. **统一小写再比较**：`Character.toLowerCase` 同时处理大小写，避免 `A` 和 `a` 被判成不相等
4. **空串是回文**：`leftIndex=0, rightIndex=-1`，外层循环条件不成立直接返回 `true`，无需特判
5. **数字也参与比较**：`'0'~'9'` 在 `isAlphanumeric` 里单独列出，`"0P"` 这种数字字母混合会被正确判为 `false`

---

## 延伸思考

| 题目 | 关联点 |
|------|--------|
| #680 Valid Palindrome II | 允许删除至多一个字符——双指针遇到不等时，分别尝试跳过左或右再比较一次 |
| #234 Palindrome Linked List | 链表版回文——快慢指针找中点 + 反转后半段，再双指针比对 |
| #9 Palindrome Number | 整数回文——不转字符串，通过反转一半数字来比较 |
