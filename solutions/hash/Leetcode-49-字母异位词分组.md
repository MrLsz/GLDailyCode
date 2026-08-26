# LeetCode 49 - Group Anagrams（字母异位词分组）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | https://leetcode.cn/problems/group-anagrams/ |
| 类别 | 哈希表 |
| 关联题目 | #242 有效的字母异位词, #438 找到字符串中所有字母异位词 |

---

## 题目描述

给你一个字符串数组，请你将**字母异位词**组合在一起。可以按任意顺序返回结果列表。

**字母异位词**是由重新排列源单词的所有字母得到的一个新单词。

### 示例

```
输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
输出: [["bat"],["nat","tan"],["ate","eat","tea"]]

输入: strs = [""]
输出: [[""]]

输入: strs = ["a"]
输出: [["a"]]
```

### 约束

- `1 <= strs.length <= 10^4`
- `0 <= strs[i].length <= 100`
- `strs[i]` 仅包含小写字母

---

## 解题思路

### 核心思想：为「异位词」设计一个与顺序无关的唯一 key

异位词的字母组成完全相同，只是排列顺序不同。要把它们归到同一组，本质是**给每个字符串计算一个「与顺序无关」的唯一标识（key）**，key 相同的字符串就是同一组异位词。

设计 key 有两种思路：

1. **排序**：异位词排序后会得到完全相同的字符串，直接用排序结果当 key
2. **计数**：统计每个字母出现的次数，用「26 个字母的频次」当 key

### 方法一：排序

对每个字符串按字符排序，排序后的字符串作为 HashMap 的 key，把原字符串归入对应分组。

```
遍历每个字符串:
  key = 字符串按字符排序后的结果
  map[key].add(原字符串)
```

因为异位词排序后必然相同，非异位词排序后必然不同，所以排序结果天然是「与顺序无关」的完美 key。

#### 复杂度分析（方法一）

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n·k·log k) — n 个字符串，每个排序 O(k·log k) |
| 空间 | O(n·k) — HashMap 存储所有字符串 |

### 方法二：计数

排序的瓶颈在于 O(k·log k) 的排序本身。注意到题目约束 **`strs[i]` 仅包含小写字母**，只有 26 种字符，因此可以用一个长度 26 的计数数组记录每个字母的出现次数，再把频次编码成 key——省掉了排序。

```
遍历每个字符串:
  count[26] 统计每个字母出现次数
  key = 把 count 编码成字符串（如 "#2#1#0#...#0"）
  map[key].add(原字符串)
```

#### 复杂度分析（方法二）

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n·k) — n 个字符串，每个计数 O(k)，编码 key O(26) |
| 空间 | O(n·k) — HashMap 存储所有字符串 |

### 两种方法对比

| 维度 | 排序 | 计数 |
|------|------|------|
| key 来源 | 排序后的字符串 | 26 字母频次编码 |
| 时间 | O(n·k·log k) | O(n·k) |
| 适用场景 | 字符集任意 | 字符集有限（如仅小写字母） |

> 计数法在「字符集较小」时省掉了 log k 因子，时间更优；代价是编码出的 key 长度固定为 26 段，常数稍大。

---

## 代码实现

### 方法一：排序（存下标）

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Leetcode_49 {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> resultList = new ArrayList<>();
        if (strs == null || strs.length == 0) {
            return resultList;
        }

        // key = 排序后的字符串, value = 原字符串的下标列表
        HashMap<String, List<Integer>> hashMap = new HashMap<>();
        for (int index = 0; index < strs.length; index++) {
            char[] tempChars = strs[index].toCharArray();
            Arrays.sort(tempChars);
            String tempString = new String(tempChars);

            List<Integer> tempList = hashMap.get(tempString);
            if (tempList == null) {
                tempList = new ArrayList<>();
                tempList.add(index);
                hashMap.put(tempString, tempList);
            } else {
                tempList.add(index);
            }
        }

        // 根据下标列表取回原字符串，组装结果
        for (Map.Entry<String, List<Integer>> entry : hashMap.entrySet()) {
            List<String> tempList = new ArrayList<>();
            for (int index = 0; index < entry.getValue().size(); index++) {
                tempList.add(strs[entry.getValue().get(index)]);
            }
            resultList.add(tempList);
        }

        return resultList;
    }
}
```

**写法要点**：
- 这里 value 存的是**下标列表**（`List<Integer>`），最后再按下标从 `strs` 取回原字符串；也可以直接存字符串列表（见下），少一步回查
- `tempList == null` 表示该 key 首次出现，需要先 new 再 put；否则直接 `add`

### 方法一（变体）：排序（直接存字符串）

把下标回查这一步省掉，value 直接存字符串，代码更简洁：

```java
import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            List<String> list = map.get(key);
            if (list == null) {
                list = new ArrayList<>();
                map.put(key, list);
            }
            list.add(s);
        }

        return new ArrayList<>(map.values());
    }
}
```

### 方法二：计数

```java
import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            // 1. 统计 26 个字母的频次
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }

            // 2. 将频次数组编码为 key（用 # 分隔，避免数字粘连产生歧义）
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 26; i++) {
                sb.append('#');
                sb.append(count[i]);
            }
            String key = sb.toString();

            // 3. 归组
            List<String> list = map.get(key);
            if (list == null) {
                list = new ArrayList<>();
                map.put(key, list);
            }
            list.add(s);
        }

        return new ArrayList<>(map.values());
    }
}
```

**写法要点**：
- `count[c - 'a']`：字符映射到 0~25 的下标，天然对应 26 个字母的位置
- **为什么用 `#` 分隔**：若直接拼接数字，`count = [1, 12]` 和 `count = [11, 2]` 会得到相同的 `"112"`，产生歧义；加 `#` 分隔后变成 `"#1#12"` 与 `"#11#2"`，互不混淆
- key 的长度固定为 26 段，只要两个字符串的字母频次完全一致，key 就相同

---

## 关键点总结

1. **本质是「与顺序无关的 key」**：异位词的字母组成相同、顺序不同，所以 key 必须忽略顺序——排序和计数正是两种「抹平顺序」的手段
2. **排序法通用，计数法更快**：排序法不依赖字符集，任何字符都能用；计数法利用「仅 26 个小写字母」的约束，把时间从 O(n·k·log k) 降到 O(n·k)
3. **key 编码要防歧义**：计数法拼接频次时用 `#` 分隔，避免数字粘连导致不同频次数组映射到同一个 key
4. **HashMap 的分组套路**：`key 不存在 → new 列表并 put`，`key 存在 → 直接 add`，是分组类题目的标准写法
5. **value 存下标 vs 存字符串**：两者等价，存字符串更简洁（省一次回查），存下标则在需要保留原始位置信息时有意义

---

## 延伸思考

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #242 | 有效的字母异位词 | 只判断两个字符串是否异位，同样用排序或计数 |
| #438 | 找到字符串中所有字母异位词 | 在长串中找所有异位子串，用滑动窗口 + 计数 |
