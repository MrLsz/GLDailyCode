# LeetCode 1047 - Remove All Adjacent Duplicates In String（删除字符串中的所有相邻重复项）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [删除字符串中的所有相邻重复项](https://leetcode.cn/problems/remove-all-adjacent-duplicates-in-string/) |
| 类别 | 栈 |

---

## 题目描述

给出由小写字母组成的字符串 `s`，**重复项删除操作**会选择两个相邻且相同的字母并删除。在 `s` 上反复执行重复项删除操作，直到无法继续删除。在完成所有重复项删除操作后返回最终的字符串。答案保证唯一。

### 示例

```
输入：s = "abbaca"
输出："ca"
解释：删除 "bb" 得 "aaca"，再删除 "aa" 得 "ca"。
```

```
输入：s = "azxxzy"
输出："ay"
```

### 约束

- `1 <= s.length <= 10^5`
- `s` 仅由小写英文字母组成

---

## 解题思路

### 核心思想：栈——新字符与栈顶相同则「对撞消除」

反复删除相邻重复项，等价于一次线性扫描 + 栈：每读一个字符，若与栈顶相同，说明这两个字符会消除（且消除后可能使前一个字符与更前面的字符相邻，产生连锁消除，这正是栈后进先出的优势）；不同则入栈。扫描结束时从栈底到栈顶就是最终字符串。

走查 `s = "abbaca"`：

```
'a' → 栈 [a]
'b' → 栈 [a, b]
'b' == 栈顶 → 弹出 → 栈 [a]
'a' == 栈顶 → 弹出 → 栈 []
'c' → 栈 [c]
'a' → 栈 [c, a]
结果 = "ca" ✓
```

注意 `"abbaca"` 中删除 `bb` 后两个 `a` 变成相邻——这种「消除引发的连锁相邻」只有栈结构能自然处理：弹出 `b` 后，新字符 `a` 直接面对的就是之前压入的 `a`。

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n) — 每个字符入栈/出栈至多一次 |
| 空间 | O(n) — 栈存最终结果 |

---

## 代码实现

### 思路

1. 用 `ArrayDeque` 当栈逐字符处理，栈顶相同则 `pop`，否则 `push`；
2. 结束后依次 `pop` 拼接（得到逆序），再 `reverse` 还原。

### 代码

```java
public String removeDuplicates(String s) {
    Deque<Character> stack = new ArrayDeque<>();
    for (char c : s.toCharArray()) {
        if (!stack.isEmpty() && stack.peek() == c) {
            stack.pop();
        } else {
            stack.push(c);
        }
    }

    StringBuilder sb = new StringBuilder();
    while (!stack.isEmpty()) {
        sb.append(stack.pop());
    }
    return sb.reverse().toString();
}
```

---

## 关键点

1. **为什么是栈**：消除一对字符后，其两侧字符会「贴」到一起，可能引发新的消除；栈顶恰好始终代表「当前未消除序列的最后一个字符」，新字符只须与它比较即可，一进一出 O(1)。

2. **弹出即消除、结果唯一**：无论按什么顺序消除，最终字符串唯一（题目保证），所以贪心地边扫边消是安全的。

3. **出栈顺序是反的**：`ArrayDeque` 从头部 `pop`，拼出的串是最终串的逆序，末尾 `reverse` 还原；也可把栈换成 `StringBuilder`（用其末尾做栈顶），省去反转。

4. **等价优化——双指针原地写法**：让 `StringBuilder`/字符数组充当栈（`top` 指针），`chars[top++] = c` / `top--`，空间降到 O(n) 常数更小，思路完全一致。

5. **对照「匹配括号」题**：#20 有效括号是本题的带条件版本（消除条件从「相同」变成「配对」），栈的用法一模一样，属同源模板。
