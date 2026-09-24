# LeetCode 394 - Decode String（字符串解码）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [字符串解码](https://leetcode.cn/problems/decode-string/) |
| 类别 | Stack · 栈 |
| 关联题目 | #20 有效括号、#150 逆波兰表达式求值、#682 棒球比赛 |

---

## 题目描述

给定一个经过编码的字符串，返回它解码后的字符串。

编码规则为：`k[encoded_string]`，表示其中方括号内部的 `encoded_string` 正好重复 `k` 次。注意 `k` 保证为正整数。

你可以认为输入字符串总是有效的；输入字符串中没有额外的空格，且输入的方括号总是符合格式要求的。此外，原始数据不包含数字，所有的数字只表示重复的次数 `k`，例如不会出现 `3a` 或 `2[4]` 的输入。

### 示例

```
输入：s = "3[a]2[bc]"
输出："aaabcbc"
```

```
输入：s = "3[a2[c]]"
输出："accaccacc"
```

```
输入：s = "2[abc]3[cd]ef"
输出："abcabccdcdcdef"
```

### 约束

- `1 <= s.length <= 30`
- `s` 由小写英文字母、数字和方括号 `'[]'` 组成
- `s` 保证是一个有效的输入
- `s` 中所有整数的取值范围为 `[1, 300]`

---

## 解题思路

### 核心思想：用栈按「从内到外」的顺序展开嵌套括号

`3[a2[c]]` 这类输入，必须先解码最内层的 `2[c]` 得到 `cc`，才能再解外层 `3[a + cc]` 得到 `accaccacc`。这种「内层先处理、外层后处理」的顺序正是栈的 **LIFO** 特性——`]` 出现时，栈顶到最近的 `[` 之间，恰好就是当前最内层括号里的内容。

具体做法：把字符逐个压入栈，一旦遇到 `]`，说明一个括号闭合了，就执行一次「弹出 → 展开 → 压回」：

1. **弹出子串**：不断弹出栈顶字符直到遇到 `[`，这些字符就是括号内的 `encoded_string`，因为是从后往前弹的，要 `reverse` 一下才恢复原顺序；再弹掉那个 `[`；
2. **解析重复次数**：`[` 前面紧挨着的就是数字 `k`（可能多位，如 `12[a]`），从栈顶逐个弹出数字，按个位、十位、百位…累加；
3. **展开压回**：把子串重复 `k` 次，重新压回栈，这样外层括号处理时就能拿到已经展开好的内容。

遍历结束后，栈里剩下的字符顺序就是最终答案。

以 `3[a2[c]]` 为例：

| 步骤 | 栈内容 | 说明 |
|------|--------|------|
| 读 `3[a2[c` | `3[a2[c` | 非 `]` 全部入栈 |
| 遇 `]` | 弹出 `c`，再弹 `[`，解析数字 `2` | 内层：`c` 重复 2 次 |
| 压回 | `3[acc` | `cc` 压回，栈变为 `3[a` + `cc` |
| 遇 `]` | 弹出 `cca`，再弹 `[`，解析数字 `3` | 外层：`acc` 重复 3 次 |
| 压回 | `accaccacc` | 展开完成 |

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(S) — S 是最终输出字符串的长度，每个字符最多入栈、出栈常数次 |
| 空间 | O(S) — 栈最多保存展开后的全部字符 |

---

## 代码实现

### 思路

1. 空串直接返回 `""`（防御性处理）；
2. 用 `Deque<Character>` 当栈（`addLast`/`pollLast`/`peekLast` 对应 push/pop/peek），遍历每个字符，非 `]` 一律 `addLast` 入栈；
3. 遇 `]` 时：弹出字符到 `[` 为止并 `reverse` 得到 `subString`，弹掉 `[`，再弹出数字按位累加得到 `repeatValue`；
4. 把 `subString` 重复 `repeatValue` 次压回栈；
5. 遍历结束，从栈底到栈顶（`pollFirst`）拼出结果。

### 代码

```java
public String decodeString(String s) {
    if (s == null || s.length() == 0) {
        return "";
    }

    // 用栈存字符：遇到 ']' 时弹出括号内字符、解析重复次数，再把展开后的字符压回
    Deque<Character> stack = new ArrayDeque<>();
    for (char ch : s.toCharArray()) {
        if (ch != ']') {
            stack.addLast(ch);
            continue;
        }

        // 弹出 '[' 到 ']' 之间的字符，反转后得到括号内的子串
        StringBuilder subString = new StringBuilder();
        while (stack.peekLast() != '[') {
            subString.append(stack.pollLast());
        }
        subString.reverse();
        stack.pollLast(); // 弹出 '['

        // 解析重复次数（可能有多位数字），从个位到高位累加
        int repeatValue = 0;
        int repeatBase = 1;
        while (!stack.isEmpty() && stack.peekLast() >= '0' && stack.peekLast() <= '9') {
            repeatValue += (stack.pollLast() - '0') * repeatBase;
            repeatBase *= 10;
        }

        // 把子串重复 repeatValue 次压回栈
        for (int i = 0; i < repeatValue; i++) {
            for (int j = 0; j < subString.length(); j++) {
                stack.addLast(subString.charAt(j));
            }
        }
    }

    // 栈中剩下的字符按顺序拼成最终结果
    StringBuilder result = new StringBuilder();
    while (!stack.isEmpty()) {
        result.append(stack.pollFirst());
    }

    return result.toString();
}
```

### 复杂度

- **时间 O(S)**：S 为最终输出字符串长度，每个字符入栈、出栈、压回都是常数次。
- **空间 O(S)**：栈最多容纳展开后的全部字符。

---

## 关键点

1. **为什么用栈**：嵌套括号必须「从内到外」解码，而 `]` 出现时，栈顶到最近 `[` 之间正好就是最内层括号的内容，栈的 LIFO 特性天然匹配这一顺序，不需要递归或回溯。

2. **子串要 `reverse`**：弹出时是从后往前取字符，`subString` 里是倒序的（如 `c` 弹出的顺序和原串相反），必须 `reverse()` 才恢复成正确的 `encoded_string`。

3. **重复次数可能多位，要按位累加**：`12[a]` 里的数字是 `12` 不是 `1`。弹出数字时按「从个位到高位」累加——`repeatBase` 从 1 开始、每弹一位乘 10，`repeatValue += 数字 × repeatBase`，才能正确处理多位数。

4. **展开后要压回栈**：内层展开完（如 `2[c]` → `cc`）必须重新压回栈，这样外层括号遇到它的 `]` 时，弹出的才是展开后的完整内容（`acc` 而不是 `a2[c]`），保证「先内后外」逐层展开。

5. **`Deque` 双向操作**：`addLast`/`pollLast`/`peekLast` 在尾部模拟栈顶，最后用 `pollFirst` 从头取出，因为遍历结束后栈内字符从底到顶的顺序就是最终结果顺序，无需再 `reverse`。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#20](https://leetcode.cn/problems/valid-parentheses/) | 有效括号 | 同为栈处理括号，但只做「括号匹配校验」，不涉及内容展开 |
| [#150](https://leetcode.cn/problems/evaluate-reverse-polish-notation/) | 逆波兰表达式求值 | 栈保存中间结果，遇操作符弹出运算，与本题「遇 `]` 弹出展开」同构 |
| [#682](https://leetcode.cn/problems/baseball-game/) | 棒球比赛 | 栈保存得分，按操作符对栈顶做 push/pop/peek，是更简单的栈应用 |
