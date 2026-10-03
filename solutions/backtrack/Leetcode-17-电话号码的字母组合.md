# LeetCode 17 - Letter Combinations of a Phone Number（电话号码的字母组合）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [电话号码的字母组合](https://leetcode.cn/problems/letter-combinations-of-a-phone-number/) |
| 类别 | 回溯（Backtracking） |
| 关联题目 | #22 括号生成 · #46 全排列 · #77 组合 |

---

## 题目描述

给定一个仅包含数字 `2-9` 的字符串，返回它能表示的所有字母组合。数字到字母的映射与电话按键相同（`2 → abc`，`3 → def`，……，`9 → wxyz`），`1` 不对应任何字母。

示例：

```
示例 1：
输入：digits = "23"
输出：["ad","ae","af","bd","be","bf","cd","ce","cf"]

示例 2：
输入：digits = ""
输出：[]

示例 3：
输入：digits = "2"
输出：["a","b","c"]
```

约束：

- `0 <= digits.length <= 4`
- `digits[i]` 是范围 `['2','9']` 的数字

## 解题思路

这是「多组选择各取一个」的经典回溯题：第一个数字选一个字母，第二个数字再选一个字母……一直选到最后一个数字，拼起来就是一个组合。

骨架很直接：

1. **`dataArray` 做数字到字母的映射**：数组下标就是数字本身，`dataArray[2] = "abc"`、`dataArray[7] = "pqrs"`……这样 `digits.charAt(step) - '0'` 拿到数字后，直接 `dataArray[number]` 取出对应的字母串，`0` 和 `1` 的位置留空串占位。
2. **`step` 表示当前处理到第几个数字**：递归每深入一层，`step` 加一，指向下一个数字；终止条件 `pathBuilder.length() == digits.length()` 表示所有数字都选完了，收集当前拼接结果。
3. **`for` 遍历当前数字对应的所有字母**：对 `tempString` 里的每个字母做「选择 → 递归 → 撤销」，`append` 加入路径，`deleteCharAt` 撤销最后一位，这是回溯的成对动作。

需要特别处理**空输入**：`digits` 为空串时，`step` 还没走、`pathBuilder` 长度 0 就等于 `digits.length()` 0，若不拦截会错误地收集到一个空字符串 `""`。所以入口先判断 `digits` 为空直接返回空列表，符合题目「空输入返回 `[]`」的要求。

## 代码实现

```java
import java.util.*;

public class Leetcode_17 {
    private List<String> resultList = new ArrayList<>();

    public List<String> letterCombinations(String digits) {
        if (digits == null || digits.isEmpty()) {
            return resultList;
        }

        String[] dataArray = new String[]{
            "",
            "",
            "abc",
            "def",
            "ghi",
            "jkl",
            "mno",
            "pqrs",
            "tuv",
            "wxyz"
        };

        backtrack(dataArray, 0, digits, new StringBuilder());
        return resultList;
    }

    private void backtrack(String[] dataArray, int step, String digits, StringBuilder pathBuilder) {
        if (pathBuilder.length() == digits.length()) {
            resultList.add(pathBuilder.toString());
            return;
        }

        int number = digits.charAt(step) - '0';
        String tempString = dataArray[number];

        for (int index = 0; index < tempString.length(); index++) {
            pathBuilder.append(tempString.charAt(index));
            backtrack(dataArray, step + 1, digits, pathBuilder);
            pathBuilder.deleteCharAt(pathBuilder.length() - 1);
        }
    }
}
```

复杂度：时间 O(3^m · 4^n)（m 个「3 字母」数字、n 个「4 字母」数字，结果总数就是所有字母组合数）；空间 O(digits.length)（递归栈深度等于数字个数）。

## 关键点

1. **空串必须提前拦截**：`digits = ""` 时若直接进回溯，终止条件 `0 == 0` 立刻成立，会把空串 `""` 当成一个结果收集进去，返回 `[""]` 而不是 `[]`。入口的 `if (digits == null || digits.isEmpty())` 就是堵住这个边界。
2. **`dataArray` 下标即数字**：数组第 0、1 位放空串，让 `dataArray[number]` 的下标和数字一一对应，省去手动 `switch` 或 `HashMap` 映射。
3. **`step` 推进与 `pathBuilder.length()` 同步**：每选一个字母 `pathBuilder` 长度加 1，`step` 也加 1 指向下一个数字，所以终止条件用「路径长度 == 数字个数」判断是否选满，和 `step` 判断等价。
4. **`append` / `deleteCharAt` 成对**：`StringBuilder` 做路径时，进入分支 `append` 一个字符，递归返回后 `deleteCharAt(末尾)` 撤销，保证每次回到本层时路径状态干净，能继续尝试本层的下一个字母。
