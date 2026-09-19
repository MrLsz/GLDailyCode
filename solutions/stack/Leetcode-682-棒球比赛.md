# LeetCode 682 - Baseball Game（棒球比赛）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [棒球比赛](https://leetcode.cn/problems/baseball-game/) |
| 类别 | Stack · 栈 |
| 关联题目 | #20 有效括号、#150 逆波兰表达式求值、#1047 删除字符串中的所有相邻重复项 |

---

## 题目描述

你现在是一场采用特殊赛制棒球比赛的记录员。这场比赛由若干回合组成，过去几回合的得分可能会影响以后几回合的得分。

比赛开始时，记录是空白的。你会得到一个记录操作的字符串列表 `operations`，其中 `operations[i]` 是你需要记录的第 i 项操作，遵循以下规则：

- 整数 `x`：本回合新获得分数 `x`
- `"+"`：本回合新获得的得分是**前两次得分的总和**（题目保证此时前面存在两个有效分数）
- `"D"`：本回合新获得的得分是**前一次得分的两倍**（题目保证此时前面存在一个有效分数）
- `"C"`：**前一次得分无效**，将其从记录中移除（题目保证此时前面存在一个有效分数）

返回记录中所有得分的总和。

### 示例

```
输入：operations = ["5","2","C","D","+"]
输出：30
解释：
"5"  -> 记录加 5，记录现在是 [5]
"2"  -> 记录加 2，记录现在是 [5, 2]
"C"  -> 移除前一次得分，记录现在是 [5]
"D"  -> 记录加 2 * 5 = 10，记录现在是 [5, 10]
"+"  -> 记录加 5 + 10 = 15，记录现在是 [5, 10, 15]
总和 = 5 + 10 + 15 = 30
```

```
输入：operations = ["5","-2","4","C","D","9","+","+"]
输出：27
解释：
"5"   -> 记录加 5，记录现在是 [5]
"-2"  -> 记录加 -2，记录现在是 [5, -2]
"4"   -> 记录加 4，记录现在是 [5, -2, 4]
"C"   -> 移除前一次得分，记录现在是 [5, -2]
"D"   -> 记录加 2 * -2 = -4，记录现在是 [5, -2, -4]
"9"   -> 记录加 9，记录现在是 [5, -2, -4, 9]
"+"   -> 记录加 -4 + 9 = 5，记录现在是 [5, -2, -4, 9, 5]
"+"   -> 记录加 9 + 5 = 14，记录现在是 [5, -2, -4, 9, 5, 14]
总和 = 5 - 2 - 4 + 9 + 5 + 14 = 27
```

```
输入：operations = ["1"]
输出：1
```

### 约束

- `1 <= operations.length <= 1000`
- `operations[i]` 为 `"C"`、`"D"`、`"+"`，或一个表示整数的字符串，整数范围 `[-3 * 10^4, 3 * 10^4]`
- 对 `"+"` 操作，保证此时前面存在两个有效分数
- 对 `"C"` 和 `"D"` 操作，保证此时前面存在一个有效分数

---

## 解题思路

### 核心思想：栈的 LIFO 特性天然匹配「只依赖最近得分」的操作

四种操作里，`"D"`、`"+"`、`"C"` 全都只跟「最近一次」或「最近两次」得分有关，整数操作则是直接入列。这正是**后进先出（LIFO）**模式——最新记的分数最先被读取、被移除。用一个栈保存「每一轮的有效得分」，四种操作直接映射为栈的基本动作：

| 操作 | 含义 | 栈动作 |
|------|------|--------|
| 整数 `x` | 新得 `x` 分 | `push(x)` |
| `"D"` | 前一次得分的两倍 | `push(peek() * 2)` |
| `"+"` | 前两次得分之和 | `push(前两项之和)` |
| `"C"` | 前一次得分无效 | `pop()` |

遍历结束后，栈里剩下的就是全程的有效得分，累加即为答案。

以示例 1 `["5","2","C","D","+"]` 为例：

| 操作 | 栈（栈顶在右） | 说明 |
|------|----------------|------|
| 初始 | [] | — |
| "5" | [5] | push 5 |
| "2" | [5, 2] | push 2 |
| "C" | [5] | pop 移除 2 |
| "D" | [5, 10] | push 5×2=10 |
| "+" | [5, 10, 15] | push 5+10=15 |

累加 `5 + 10 + 15 = 30`。

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n) — 遍历 operations 一次，每次操作只做常数次栈操作，最后累加再走一遍 |
| 空间 | O(n) — 栈最多保存 n 个得分 |

---

## 代码实现

### 思路

1. 空数组直接返回 0（防御性处理）；
2. 用 `LinkedList<Integer>` 当栈（`push`/`pop`/`peek` 对应 `addFirst`/`removeFirst`/`getFirst`），保存每一轮的有效得分；
3. 遍历 `operations`，按四种操作分别 `push`/`pop`；
4. 遍历结束，逐个 `pop` 累加，返回总和。

### 代码

```java
public int calPoints(String[] operations) {
    if (operations == null || operations.length == 0) {
        return 0;
    }

    // 用 LinkedList 当栈，栈中保存每一轮的「有效得分」
    LinkedList<Integer> scoreStack = new LinkedList<>();
    for (String operation : operations) {
        if (operation.equals("C")) {
            // 前一次得分无效，直接移除栈顶
            scoreStack.pop();
        } else if (operation.equals("D")) {
            // 本轮得分 = 前一次得分的两倍
            int topValue = scoreStack.peek();
            scoreStack.push(topValue * 2);
        } else if (operation.equals("+")) {
            // 本轮得分 = 前两次得分之和：先弹出栈顶，peek 第二项，再依次压回
            int topValue = scoreStack.pop();
            int secondValue = scoreStack.peek();
            scoreStack.push(topValue);
            scoreStack.push(topValue + secondValue);
        } else {
            // 数字：本轮得分就是该整数
            scoreStack.push(Integer.parseInt(operation));
        }
    }

    // 累加栈中所有得分
    int totalScore = 0;
    while (!scoreStack.isEmpty()) {
        totalScore += scoreStack.pop();
    }

    return totalScore;
}
```

### 复杂度

- **时间 O(n)**：一趟遍历，每种操作只做常数次栈操作，最后累加再走一遍栈。
- **空间 O(n)**：栈最多保存 n 个得分。

---

## 关键点

1. **为什么用栈**：`"D"`、`"+"`、`"C"` 三个操作都只跟「最近 1~2 次得分」相关，是最典型的 LIFO 模式。栈顶就是「前一次得分」，栈顶下一个就是「前两次得分中的第二个」，用 `peek`/`pop` 能 O(1) 拿到。

2. **`"+"` 的实现顺序不能乱**：要得到「前两次得分之和」，必须先 `pop` 出栈顶（前一次得分 `topValue`），这时 `peek` 拿到的是「前两次中的第二个」`secondValue`，然后**先把 `topValue` 压回去、再压入 `topValue + secondValue`**。如果先压入和、再压回 `topValue`，栈顶顺序就反了，后续操作会算错。

3. **`LinkedList` 当作栈**：`LinkedList` 实现了 `Deque`，`push` = `addFirst`（在头部插入）、`pop` = `removeFirst`（移除头部）、`peek` = `getFirst`（取头部不删）。栈顶就是链表的头部，比遗留的 `Stack` 类性能更好（`Stack` 是 `Vector` 子类，每次操作有同步开销）。

4. **最后累加可以直接 `pop`**：因为栈只用这一轮，遍历结束后栈里的顺序无所谓，直接 `while (!isEmpty()) totalScore += pop()` 逐个弹出累加即可，不用再维护一个游标遍历。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#20](https://leetcode.cn/problems/valid-parentheses/) | 有效括号 | 同为栈的 LIFO 应用，维护「未匹配左括号」，用右括号匹配栈顶 |
| [#150](https://leetcode.cn/problems/evaluate-reverse-polish-notation/) | 逆波兰表达式求值 | 同样是遍历操作符、用栈保存中间结果，「四则运算」类比本题的 `"+"`/`"D"` |
| [#1047](https://leetcode.cn/problems/remove-all-adjacent-duplicates-in-string/) | 删除字符串中的所有相邻重复项 | 栈保存字符，遇到与栈顶相同就 `pop`，类比本题的 `"C"` 移除最近元素 |
