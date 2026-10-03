# LeetCode 22 - Generate Parentheses（括号生成）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | https://leetcode.cn/problems/generate-parentheses/ |
| 类别 | 回溯 |
| 关联题目 | #17 电话号码的字母组合, #46 全排列, #78 子集, #79 单词搜索 |

---

## 题目描述

数字 `n` 代表生成括号的对数，请你设计一个函数，用于能够生成所有可能的并且**有效**的括号组合。

### 示例

```
输入：n = 3
输出：["((()))","(()())","(())()","()(())","()()()"]

输入：n = 1
输出：["()"]
```

### 约束

- `1 <= n <= 8`

---

## 解题思路

### 核心思想：回溯 + 括号合法性剪枝

生成括号的每一步都有两个选择：加 `'('` 或加 `')'`。但不是所有选择都合法，需要两条规则约束：

1. **左括号**：只要已放左括号数 `leftCount < n`，就可以继续放 `'('`
2. **右括号**：只有 `rightCount < leftCount` 时才能放 `')'`——右括号不能比左括号多，否则序列一定无效

当字符串长度达到 `2n`（左右括号都用完）时，就是一个完整有效的组合。

```
recursion(path, n, left, right):
  path.length == 2n → 收集结果，返回
  left < n         → path + '('，递归(left+1)，撤销
  right < left     → path + ')'，递归(right+1)，撤销
```

> 这两条规则是「剪枝」：不做任何规则之外的尝试，从根上保证生成出来的每一条都是合法括号，无需最后再校验。

### 回溯过程（n = 2）

```text
                    ""
                 /      \
               "("        (不能先放 ')'，right<left 不满足)
              /   \
           "(("    "()"
          /   \      \
       "(()"  (不能 "(((" left==2)   "()("
         |                          |
       "(())" ✓                    "()()" ✓

共 2 个有效组合："(())"、"()()"
```

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(4^n / √n) — 结果数量是卡特兰数 `C_n = 1/(n+1)·C(2n, n)`，每条结果长度 2n，整体渐进为 4^n / n^1.5 量级 |
| 空间 | O(n) — 递归栈深度最大 2n，`StringBuilder` 占用 O(n)，`resultList` 不计入额外空间 |

---

## 代码实现

### Java

```java
package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_22 {

    private List<String> resultList = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        recursion(new StringBuilder(), n, 0, 0);
        return resultList;
    }

    public void recursion(StringBuilder pathStringBuilder, int n, int leftCount, int rightCount) {
        if (pathStringBuilder.length() == n * 2) {
            resultList.add(pathStringBuilder.toString());
            return;
        }

        if (leftCount < n) {
            pathStringBuilder.append('(');
            recursion(pathStringBuilder, n, leftCount + 1, rightCount);
            pathStringBuilder.deleteCharAt(pathStringBuilder.length() - 1);
        }

        if (rightCount < leftCount) {
            pathStringBuilder.append(')');
            recursion(pathStringBuilder, n, leftCount, rightCount + 1);
            pathStringBuilder.deleteCharAt(pathStringBuilder.length() - 1);
        }
    }
}
```

**写法要点**：

- 用 `StringBuilder` 维护当前路径，`append` 做选择、`deleteCharAt` 做撤销——回溯的「改、递归、还原」三连
- 两个 `if` 是并列关系而非 `if/else`：一个位置可以先后尝试「加左括号」和「加右括号」两条分支
- 右括号的约束是 `rightCount < leftCount`（不是 `< n`），这是保证括号合法性的关键
- 终止条件用 `length == n * 2`，比同时判断 `left == n && right == n` 更简洁，因为长度够了必然两数都用完

---

## 关键点总结

1. **两条合法性规则**：`leftCount < n` 才能加 `'('`，`rightCount < leftCount` 才能加 `')'`，从源头保证每条结果有效
2. **回溯三连**：`append` → `recursion` → `deleteCharAt`，选择、递归、撤销
3. **两个 `if` 并列**：同一层要尝试两个分支，不能写成 `else` 否则会漏解
4. **结果数量是卡特兰数**：这是回溯题「指数级输出」的典型，n=8 时也仅 1430 个，可接受
5. **`StringBuilder` 比 `String` 拼接高效**：`String` 每次拼接新建对象，回溯频繁改路径用 `StringBuilder` 更合适
