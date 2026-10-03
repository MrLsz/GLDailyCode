# LeetCode 131 - Palindrome Partitioning（分割回文串）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [分割回文串](https://leetcode.cn/problems/palindrome-partitioning/) |
| 类别 | 回溯（Backtracking） |
| 关联题目 | #93 复原 IP 地址 · #5 最长回文子串 · #77 组合 |

---

## 题目描述

给定一个字符串 `s`，将 `s` 分割成一些子串，使每个子串都是**回文串**。返回所有可能的分割方案。

示例：

```
示例 1：
输入：s = "aab"
输出：[["a","a","b"],["aa","b"]]

示例 2：
输入：s = "a"
输出：[["a"]]
```

约束：

- `1 <= s.length <= 16`
- `s` 仅由小写英文字母组成

## 解题思路

这题的难点在于「分割」本身就是一层回溯：每个位置都有「割一刀」和「不割」两种选择，把原串切成若干段，每段都要求是回文。

回溯的骨架和组合题一样，只是「选择」换成了「枚举分割点」：

1. **`startIndex` 标记当前待分割的起点**：`for` 循环里 `index` 从 `startIndex` 一直走到串尾，`stringBuilder` 边累积 `s.charAt(index)` 边形成子串 `s[startIndex..index]`；
2. **只有回文子串才继续往下走**：`checkString(stringBuilder)` 判断当前累积的子串是否回文，是才加入 `pathList` 并递归下一段（下一段从 `index + 1` 开始），不是就跳过，继续把 `index` 往后扩；
3. **递归时传 `new StringBuilder()` 重置**：外层循环里的 `stringBuilder` 是「累积当前这一段」用的，递归进去处理下一段时必须是全新的，所以递归参数传一个新的 `StringBuilder`，避免和外层的累积互相污染；
4. **终止条件 `startIndex == s.length()`**：说明已经切到串末尾，`pathList` 里就是一组完整的分割方案，收集一份。

`checkString` 用双指针（`beginIndex` 从头、`endIndex` 从尾）向中间夹，判断是否回文，这是回文判断的标准写法。

## 代码实现

```java
import java.util.*;

public class Leetcode_131 {
    private List<List<String>> resultList = new ArrayList<>();

    public List<List<String>> partition(String s) {
        backtrack(s, 0, new ArrayList<>(), new StringBuilder());
        return resultList;
    }

    private void backtrack(String s, int startIndex, List<String> pathList, StringBuilder stringBuilder) {
        if (startIndex == s.length()) {
            resultList.add(new ArrayList<>(pathList));
            return;
        }

        for (int index = startIndex; index < s.length(); index++) {
            stringBuilder.append(s.charAt(index));
            if (checkString(stringBuilder)) {
                pathList.add(stringBuilder.toString());
                backtrack(s, index + 1, pathList, new StringBuilder());
                pathList.remove(pathList.size() - 1);
            }
        }
    }

    private boolean checkString(StringBuilder stringBuilder) {
        if (stringBuilder == null || stringBuilder.isEmpty()) {
            return false;
        }

        int beginIndex = 0;
        int endIndex = stringBuilder.length() - 1;
        while (beginIndex < endIndex) {
            if (stringBuilder.charAt(beginIndex) != stringBuilder.charAt(endIndex)) {
                return false;
            }

            beginIndex++;
            endIndex--;
        }

        return true;
    }
}
```

复杂度：时间 O(n · 2^n)（每个位置都有「割/不割」两种选择，最坏 2^n 种分割方案，每种判回文 O(n)）；空间 O(n)（递归栈深度 + `pathList` 存储当前路径）。

## 关键点

1. **`startIndex == s.length()` 是终止条件**：它表示「上一段正好切到串尾」，此时 `pathList` 里的所有子串合起来刚好覆盖原串，且每段都是回文，可以收集。
2. **`stringBuilder` 的两种用法**：外层循环里它负责「累积当前这一段」，递归进入下一层时却要传一个全新的 `new StringBuilder()`。这个区别是本题最容易写错的地方——如果递归直接复用同一个 `stringBuilder`，下一段会把上一段的内容带进去，结果就乱了。
3. **先判回文再递归**：`if (checkString(stringBuilder))` 把「非回文子串」在进入下一层之前就剪掉，避免把明显无用的分支也搜到底。
4. **`pathList.add` / `remove` 成对**：这是回溯的标准撤销动作，`add` 之后递归，递归返回立刻 `remove` 掉最后一个，保证回到本层时路径状态是干净的。
