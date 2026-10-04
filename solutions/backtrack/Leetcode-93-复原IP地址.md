# LeetCode 93 - Restore IP Addresses（复原 IP 地址）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [复原 IP 地址](https://leetcode.cn/problems/restore-ip-addresses/) |
| 类别 | 回溯（Backtracking） |
| 关联题目 | #131 分割回文串 · #17 电话号码的字母组合 · #22 括号生成 |

---

## 题目描述

有效 IP 地址正好由四个整数（每个整数位于 `0` 到 `255` 之间组成，且不能含有前导 0）组成，整数之间用 `.` 分隔。给定一个只包含数字的字符串 `s`，返回所有可能的有效 IP 地址，用 `.` 分隔。可以按任意顺序返回答案。

示例：

```
示例 1：
输入：s = "25525511135"
输出：["255.255.11.135", "255.255.111.35"]

示例 2：
输入：s = "0000"
输出：["0.0.0.0"]

示例 3：
输入：s = "101023"
输出：["1.0.10.23","1.0.102.3","10.1.0.23","10.10.2.3","101.0.2.3"]
```

约束：

- `1 <= s.length <= 20`
- `s` 仅由数字组成

## 解题思路

本质是「把字符串切成 4 段，每段都是合法 IP 段」的**回溯**问题，和 #131 分割回文串是同一套模板。

关键在 **`checkString` 的四个合法性校验**，每一段候选都必须同时满足：

1. **非空**：段不能是空串；
2. **长度不超过 3**：IP 段最多 3 位（0~255）；
3. **值不超过 255**：`Integer.valueOf(strNumber) > 255` 时非法（长度 ≤3 时值最多 999，`Integer.valueOf` 不会溢出，前面 `length > 3` 已短路拦截超长串）；
4. **无前导 0**：长度大于 1 且首位是 `0`（如 `"01"`、`"00"`）非法。

回溯过程：

- `stepIndex` 是「当前这一段的起点」，`pathBuilder` 在 `for` 循环里**逐字符累积**，形成从 `stepIndex` 到 `index` 的候选子串；
- 每累积一个字符就用 `checkString` 检查一次，合法则把这段加入 `pathList`，递归处理 `index + 1` 之后的部分（从新的 `StringBuilder` 开始），递归返回后 `remove` 撤销；
- 终止条件 `stepIndex == s.length() && pathList.size() == 4`：字符串刚好用完且正好凑满 4 段，把 `pathList` 用 `.` 拼成结果。

如果某段已经非法（超长/超值/前导 0），继续往后累积只会更非法，这些分支会被 `checkString` 一直拦下，自然走到循环结束而无结果，不影响正确性。

## 代码实现

```java
import java.util.ArrayList;
import java.util.List;

public class Leetcode_93 {
    private List<String> resultList = new ArrayList<>();

    public List<String> restoreIpAddresses(String s) {
        backtrack(s, 0, new StringBuilder(), new ArrayList<>());
        return resultList;
    }

    private void backtrack(String s, int stepIndex, StringBuilder pathBuilder, List<String> pathList) {
        if (stepIndex == s.length() && pathList.size() == 4) {
            StringBuilder tempBuilder = new StringBuilder();
            for (String strNumber : pathList) {
                if (tempBuilder.isEmpty()) {
                    tempBuilder.append(strNumber);
                } else {
                    tempBuilder.append(".").append(strNumber);
                }
            }
            resultList.add(tempBuilder.toString());
            return;
        }

        for (int index = stepIndex; index < s.length(); index++) {
            pathBuilder.append(s.charAt(index));
            if (checkString(pathBuilder.toString())) {
                pathList.add(pathBuilder.toString());
                backtrack(s, index + 1, new StringBuilder(), pathList);
                pathList.remove(pathList.size() - 1);
            }
        }
    }

    private boolean checkString(String strNumber) {
        if (strNumber.isEmpty()
                || strNumber.length() > 3
                || Integer.valueOf(strNumber) > 255
                || (strNumber.length() > 1 && strNumber.charAt(0) == '0')) {
            return false;
        }
        return true;
    }
}
```

复杂度：时间 O(3^4)（每段最多 3 种切法，共 4 段，候选组合数上限 81，实际更小）；空间 O(1)（递归深度最多 4，`pathList` 最多 4 段）。

## 关键点

1. **`checkString` 的四条规则缺一不可**：漏掉「无前导 0」会把 `"01"` 当合法段，漏掉「≤255」会把 `"256"` 当合法段，漏掉「长度 ≤3」会让 `Integer.valueOf` 处理超长串。
2. **终止条件要同时判「用完了」和「凑满 4 段」**：`stepIndex == s.length()` 保证字符不浪费，`pathList.size() == 4` 保证段数够；两者任一不满足都不是合法解（用完但段数不够时，`for` 循环条件 `index < s.length()` 直接跳过，返回无解）。
3. **递归传 `index + 1`**：当前段占用到 `index`，下一段从 `index + 1` 开始，保证段与段不重叠、不回头。
4. **`pathBuilder` 是「逐步扩展」的用法**：它不是每层固定一段，而是在循环里不断 `append` 新字符，每次 append 都检查一次当前累积子串，合法才入 `pathList`，等于把「1 位 / 2 位 / 3 位」三种切法统一成「逐字符试探」。
