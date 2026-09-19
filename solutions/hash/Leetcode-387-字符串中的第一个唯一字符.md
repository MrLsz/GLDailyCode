# Leetcode-387-字符串中的第一个唯一字符

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [字符串中的第一个唯一字符](https://leetcode.cn/problems/first-unique-character-in-a-string/) |
| 类别 | 哈希 |
| 关联题目 | #242 有效的字母异位词、#49 字母异位词分组 |

---

## 题目描述

给定一个字符串 `s`，找到它的第一个不重复的字符，并返回它的索引。如果不存在，则返回 `-1`。

示例：

```
输入: s = "leetcode"
输出: 0
```

```
输入: s = "loveleetcode"
输出: 2
```

```
输入: s = "aabb"
输出: -1
```

约束：

- `1 <= s.length <= 10^5`
- `s` 只包含小写字母。

## 解题思路

这题要的是「**第一个**不重复的字符」，重点在「第一个」三个字——不是随便找一个不重复的，也不是统计谁出现次数最少，而是要按字符串原来的顺序，找到最早出现且只出现一次的那个字符。

所以不能只用「频次」来回答：频次只告诉你「哪些字符唯一」，却丢掉了「谁在最前面」。因此需要同时记录两样东西——每个字符**是否重复**，以及它**首次出现的位置**。这里用 `LinkedHashMap` 天然合适：

- `key` 是字符，`value` 是 `Item`（里面存 `index` 和 `repeated`）；
- `LinkedHashMap` 保持插入顺序，插入顺序恰好就是字符首次出现的顺序，最后按这个顺序遍历即可拿到「第一个」。

整体分两趟：

1. 第一趟建表：遍历 `s`，首次遇到某字符就 `put` 进去、记下位置并标记 `repeated = false`；再次遇到就把它标记成 `repeated = true`；
2. 第二趟找答案：按插入顺序遍历 `entrySet`，返回第一个 `repeated == false` 的字符的 `index`；全都被标记过则返回 `-1`。

## 代码实现

```java
class Item {
    public int index;
    public boolean repeated;

    public Item(int index, boolean repeated) {
        this.index = index;
        this.repeated = repeated;
    }
}

class Solution {
    public int firstUniqChar(String s) {
        if (s == null || s.length() == 0) {
            return -1;
        }

        // LinkedHashMap 保持插入顺序，即字符首次出现的顺序
        LinkedHashMap<Character, Item> map = new LinkedHashMap<>();
        for (int index = 0; index < s.length(); index++) {
            char tempChar = s.charAt(index);

            if (map.containsKey(tempChar)) {
                // 重复出现：标记为重复
                map.get(tempChar).repeated = true;
            } else {
                // 首次出现：记录位置，重复标记为 false
                map.put(tempChar, new Item(index, false));
            }
        }

        // 按首次出现顺序遍历，第一个未重复的字符就是答案
        for (Map.Entry<Character, Item> entry : map.entrySet()) {
            if (!entry.getValue().repeated) {
                return entry.getValue().index;
            }
        }

        return -1;
    }
}
```

复杂度：时间 O(n)，两趟线性扫描；空间 O(Σ)，Σ 为字符集大小（本题小写字母最多 26 种）。

## 关键点

1. **为什么必须用 `LinkedHashMap` 而不是普通 `HashMap`**：`HashMap` 的迭代顺序和插入顺序无关，即便你知道哪些字符唯一，也无法保证拿到的第一个就是「字符串里最早出现的」。`LinkedHashMap` 用双向链表维护插入顺序，插入顺序正好等于字符首次出现的顺序，第二轮遍历直接按序取即可。

2. **`Item` 同时存 `index` 和 `repeated` 两样东西**：`repeated` 回答「这个字符唯一吗」，`index` 回答「它第一次出现在哪」。两个信息缺一不可——只有 `repeated` 拿不到位置，只有 `index` 判断不了是否唯一。

3. **`repeated` 用 `boolean` 而非频次计数**：题目只关心「是否重复」，不关心「重复了几次」，所以标记成布尔值就够，比存 `int` 频次更省、语义也更直接。

4. **`containsKey` 判断首次 vs 重复**：第一次出现走 `put` 分支、记下位置；之后出现走 `get().repeated = true` 分支、只改标记不改位置。位置始终保留「首次出现的 index」，这是本题要返回的值。

5. **空串特判**：`s.length() == 0` 时直接返回 `-1`，避免 `map` 为空时循环和 `return` 的歧义。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #242 | 有效的字母异位词 | 同为字符频次统计，但只需判「两个串频次是否一致」，用 `int[26]` 计数数组即可，不要求保序 |
| #49 | 字母异位词分组 | 把「频次特征」作为 key 分组，用的是 `HashMap<String, List<String>>` |
