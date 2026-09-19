package gldailycode.hash;

import java.util.LinkedHashMap;
import java.util.Map;

// 记录每个字符首次出现的位置，以及是否重复出现
class Item {
    public int index;
    public boolean repeated;

    public Item(int index, boolean repeated) {
        this.index = index;
        this.repeated = repeated;
    }
}

public class Leetcode_387 {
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
