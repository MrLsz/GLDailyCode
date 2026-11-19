# LeetCode 844 - Backspace String Compare（比较含退格的字符串）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [比较含退格的字符串](https://leetcode.cn/problems/backspace-string-compare/) |
| 类别 | 字符串 · 栈 |
| 关联题目 | #1047 删除字符串中的所有相邻重复项 · #20 有效的括号 · #71 简化路径 |

---

## 题目描述

给定 `s` 和 `t` 两个字符串，当它们分别被输入到空白的文本编辑器后，如果两者相等，返回 `true`。`#` 代表退格字符。

注意：如果对空文本输入退格字符，文本继续为空。

### 示例

```
输入：s = "ab#c", t = "ad#c"
输出：true
解释：s 和 t 都会变成 "ac"。
```

```
输入：s = "ab##", t = "c#d#"
输出：true
解释：s 和 t 都会变成 ""。
```

```
输入：s = "a#c", t = "b"
输出：false
解释：s 会变成 "c"，但 t 仍然是 "b"。
```

### 约束

- `1 <= s.length, t.length <= 200`
- `s` 和 `t` 只含有小写字母以及字符 `#`

---

## 解题思路

### 核心思想：用 StringBuilder 模拟栈，把退格翻译成「出栈」

退格符 `#` 的作用是「删掉前一个字符」，这和栈的「后进先出」完全一致：普通字符是「入栈」，`#` 是「出栈」。于是把每个字符串用 `StringBuilder` 模拟一遍入栈/出栈，得到最终文本，再比较两个结果是否相等。

- 遇到普通字符 → `append`（入栈）；
- 遇到 `#` → 若栈非空则 `deleteCharAt(长度 - 1)`（出栈，删掉栈顶字符）。

```
s = "ab#c"

a → 栈 "a"
b → 栈 "ab"
# → 出栈，栈 "a"
c → 栈 "ac"
最终 "ac"
```

`#` 删的永远是「最近一个还活着的字符」，天然对应栈顶。

---

## 代码实现

### 思路

1. `convertString` 把输入字符串翻译成「处理退格后的最终文本」；
2. 遍历字符：非 `#` 直接 `append`，`#` 则判断栈非空后删除栈顶字符；
3. 主方法比较 `convertString(s)` 与 `convertString(t)` 是否相等。

### 代码

```java
public boolean backspaceCompare(String s, String t) {
    return convertString(s).equals(convertString(t));
}

public String convertString(String str) {
    StringBuilder stringBuilder = new StringBuilder();
    for (int index = 0; index < str.length(); index++) {
        if (str.charAt(index) != '#') {
            stringBuilder.append(str.charAt(index));
        } else {
            if (!stringBuilder.isEmpty()) {
                stringBuilder.deleteCharAt(stringBuilder.length() - 1);
            }
        }
    }

    return stringBuilder.toString();
}
```

### 复杂度

- **时间 O(n + m)**：`n`、`m` 分别是 `s`、`t` 的长度，各自只扫一遍。
- **空间 O(n + m)**：两个 `StringBuilder` 分别存放两个字符串的最终文本。

---

## 关键点

1. **`StringBuilder` 就是栈**：`append` 是入栈、`deleteCharAt(length - 1)` 是出栈。退格「删最近一个字符」的特性恰好对应栈顶，用 StringBuilder 直接模拟最直观。

2. **空栈退格必须判空**：`#` 出现在字符串开头（如 `"#ab"`）时栈是空的，若不判 `isEmpty` 直接 `deleteCharAt` 会越界报错。`if (!stringBuilder.isEmpty())` 正是处理「对空文本退格」这条约束。

3. **退格只删字符、不累计**：一个 `#` 只删一个字符，连续 `#` 依次删除。`"ab##"` 先删 `b` 再删 `a`，最终为空串，而不是「一个 `#` 删多个」。

4. **空间是 O(n + m) 而非 O(1)**：本题进阶要求 O(1) 空间（双指针从后往前、边扫边比），本实现用 `StringBuilder` 存了完整结果，空间 O(n + m)。这是合法解法，题目进阶属可选。

5. **比较用的是字符串 `.equals`**：`StringBuilder` 之间不能用 `==`（比的是引用），必须先 `toString()` 转成 `String` 再 `equals`，否则永远返回 `false`。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#1047](https://leetcode.cn/problems/remove-all-adjacent-duplicates-in-string/) | 删除字符串中的所有相邻重复项 | 同为「字符串 + 栈 + 条件出栈」，但删除触发条件是「当前字符等于栈顶」而非退格符 |
| [#20](https://leetcode.cn/problems/valid-parentheses/) | 有效的括号 | 同为栈的配对/消除思想，但栈里存的是「待匹配的左括号」，按类型配对 |
| [#71](https://leetcode.cn/problems/simplify-path/) | 简化路径 | 同为用栈处理字符串，但规则是「`.` 忽略、`..` 出栈、`/` 分隔」，逻辑更复杂 |
