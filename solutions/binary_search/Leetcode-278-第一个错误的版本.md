# LeetCode 278 — 第一个错误的版本

## 题目链接

<https://leetcode.cn/problems/first-bad-version/>

## 题目描述

你是产品经理，目前正带领一个团队开发新版本产品。假设你有 `n` 个版本 `[1, 2, ..., n]`，找出导致后面所有版本都出错的第一个错误版本。

你可以调用 `isBadVersion(version)` 接口来判断版本 `version` 是否在单元测试中出错。要求**尽量减少调用次数**。

## 解题思路

版本的好坏具有单调性：一旦某个版本是坏的，它后面的所有版本都是坏的。所以可以把「版本号」看成有序区间，用**二分查找**定位第一个坏版本：

- `leftNumber = 1`、`rightNumber = n`；
- 取中点 `midNumber = leftNumber + (rightNumber - leftNumber) / 2`（这样写避免 `(left + right)` 溢出）；
- 若 `isBadVersion(midNumber)` 为 true，说明坏版本在 `midNumber` 或其左边：
  - 若 `midNumber` 前面一个是好版本（或 `n == 1`），那 `midNumber` 就是第一个坏版本，直接返回；
  - 否则把 `rightNumber` 收到 `midNumber - 1`，继续往左找；
- 若 `isBadVersion(midNumber)` 为 false，说明坏版本在右边，`leftNumber = midNumber + 1`。

## 代码

```java
package gldailycode.binary_search;

public class Leetcode_278 {
    public int firstBadVersion(int n) {
        int leftNumber = 1;
        int rightNumber = n;

        while (leftNumber <= rightNumber) {
            int midNumber = leftNumber + (rightNumber - leftNumber) / 2;
            if (isBadVersion(midNumber)) {
                if (n == 1 || !isBadVersion(midNumber - 1)) {
                    return midNumber;
                } else {
                    rightNumber = midNumber - 1;
                }
            } else {
                leftNumber = midNumber + 1;
            }
        }

        return -1;

    }

    public boolean isBadVersion(int n) {
        return n == 3;
    }



}
```

> 说明：`isBadVersion` 是题目提供的接口（LeetCode 中由父类 `VersionControl` 提供）。上面代码里的 `return n == 3` 是本地调试用的 mock，实际提交时用题目的实现。

## 关键点

- 二分的「有序」体现在版本好坏的单调性上，而非数值大小；`isBadVersion(mid)` 是二分方向判断的依据。
- `midNumber = leftNumber + (rightNumber - leftNumber) / 2` 防 `int` 溢出，`n` 很大时更安全。
- `n == 1 || !isBadVersion(midNumber - 1)` 这个条件判断「当前中点是不是边界上的第一个坏版本」：前一个是好版本，当前就是第一个坏版本。
- 复杂度：O(log n) 时间（调用 `isBadVersion` 次数为对数级）、O(1) 空间。
