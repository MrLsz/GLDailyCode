# Leetcode-150-逆波兰表达式求值

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [逆波兰表达式求值](https://leetcode.cn/problems/evaluate-reverse-polish-notation/) |
| 类别 | 栈 |
| 关联题目 | #20 有效的括号、#155 最小栈、#224 基本计算器 |

---

## 题目描述

给你一个字符串数组 `tokens`，表示一个根据**逆波兰表示法**（Reverse Polish Notation，RPN，也叫后缀表达式）表示的算术表达式。

请你计算该表达式。返回一个表示表达式值的整数。

注意：

- 有效的算符为 `'+'`、`'-'`、`'*'` 和 `'/'`；
- 每个操作数（运算对象）都可以是一个整数或者另一个表达式；
- 两个整数之间的除法总是**向零截断**；
- 表达式中不含除零运算；
- 输入是一个根据逆波兰表示法表示的算术表达式；
- 答案及所有中间计算结果可以用 32 位整数表示。

示例：

```
输入：tokens = ["2","1","+","3","*"]
输出：9
解释：该算式转化为常见的中缀算术表达式为 ((2 + 1) * 3) = 9
```

```
输入：tokens = ["4","13","5","/","+"]
输出：6
解释：(4 + (13 / 5)) = 6
```

```
输入：tokens = ["10","6","9","3","+","-11","*","/","*","17","+","5","+"]
输出：22
```

约束：

- `1 <= tokens.length <= 10^4`
- `tokens[i]` 是一个算符（`"+"`、`"-"`、`"*"` 或 `"/"`），或是在范围 `[-200, 200]` 内的一个整数

## 解题思路

逆波兰表达式（后缀表达式）天生适合用栈求值，因为「操作数在前、运算符在后」的顺序恰好对应「遇到运算符时，它作用的两个操作数刚刚被压进栈顶」。整个过程一遍扫描完成，不需要处理中缀表达式里的括号优先级。

核心流程：

1. 用 `HashSet` 装 `"+"、"-"、"*"、"/"` 四个运算符，用来快速判断当前 token 是数字还是运算符；
2. 遍历 tokens：
   - 遇到数字，压栈；
   - 遇到运算符，从栈顶弹出两个操作数，做运算后再把结果压回栈；
3. 遍历结束，栈顶剩下的唯一元素就是整个表达式的值。

关键在「弹出的顺序」。栈是后进先出，所以先 `pop()` 出来的是**右操作数**（后压入的），后 `pop()` 出来的是**左操作数**（先压入的）。对 `+` 和 `*` 顺序无所谓（交换律），但对 `-` 和 `/` 顺序必须对：正确结果是 `左 - 右`、`左 / 右`。代码里 `firstValue`（先弹，右操作数）、`secondvalue`（后弹，左操作数），所以减法是 `secondvalue - firstValue`、除法是 `secondvalue / firstValue`。

以 `["4","13","5","/","+"]` 为例：

```text
4      → 栈 [4]
13     → 栈 [4, 13]
5      → 栈 [4, 13, 5]
"/"    → 弹 5、弹 13 → 13 / 5 = 2 → 栈 [4, 2]
"+"    → 弹 2、弹 4 → 4 + 2 = 6 → 栈 [6]
结果 6
```

除法向零截断由 Java 的整数除法天然保证（`13 / 5 = 2`，`-13 / 5 = -2`，都是向零截断），无需额外处理。

复杂度：时间 O(n)（每个 token 处理一次，栈操作 O(1)）；空间 O(n)（栈最坏存下所有操作数）。

## 代码实现

```java
package gldailycode.stack;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

public class Leetcode_150 {
    public int evalRPN(String[] tokens) {
        if (tokens == null || tokens.length == 0) {
            return 0;
        }

        HashSet<String> hashSet = new HashSet<>();
        Collections.addAll(hashSet, "+", "-", "*", "/");

        Deque<Integer> stack = new ArrayDeque<>();
        for (String tempString : tokens) {
            if (!hashSet.contains(tempString)) {
                stack.push(Integer.valueOf(tempString));
                continue;
            }

              if (stack.size() <= 1) {
                    return 0;
                }
            int firstValue = stack.pop();
            int secondvalue = stack.pop();
            if (tempString.equals("+")) {
              

                stack.push(firstValue + secondvalue);
            } else if (tempString.equals("-")) {
                if (stack.size() <= 1) {
                    return 0;
                }
                stack.push(secondvalue - firstValue);
            } else if (tempString.equals("*")) {
                if (stack.size() <= 1) {
                    return 0;
                }
                stack.push(firstValue * secondvalue);
            } else if (tempString.equals("/")) {
                if (stack.size() <= 1) {
                    return 0;
                }
                stack.push(secondvalue / firstValue);
            } else {
                
            }
        }

        if (stack.isEmpty()) {
            return 0;
        } else {
            return stack.pop();
        }
    }


}
```

## 关键点

1. **弹出顺序决定减法/除法的正确性**：先弹的是右操作数、后弹的是左操作数，所以 `-` 写 `secondvalue - firstValue`、`/` 写 `secondvalue / firstValue`。`+` 和 `*` 有交换律，顺序无所谓。
2. **用 `HashSet` 判断数字还是运算符**：`hashSet.contains(token)` 把「是数字」和「是运算符」两条路径分开，比逐字符判断更简洁，也避免负数（如 `"-11"`）被误判成减号。
3. **整数除法天然向零截断**：Java 的 `/` 对 `int` 就是向零截断（`13/5=2`、`-13/5=-2`），正好满足题意，不用额外处理。
4. **`ArrayDeque` 优于 `Stack`**：`Stack` 是遗留类，`ArrayDeque` 作为栈使用时性能更好，是 Java 栈的推荐写法。
5. **逆波兰无需括号和优先级**：后缀表达式的结构决定了「运算符紧跟其两个操作数之后」，用栈天然消解了中缀表达式里的括号匹配和优先级判断，这是它被选作「计算器类题基础」的原因。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #20 | 有效的括号 | 同为栈经典应用，本题是「弹两个做运算」，它弹的是「匹配括号」 |
| #155 | 最小栈 | 在基本栈上额外维护最小值，栈的应用扩展 |
| #224 | 基本计算器 | 中缀表达式求值，需要处理括号和优先级，本题是它的「简化版」（无括号） |
