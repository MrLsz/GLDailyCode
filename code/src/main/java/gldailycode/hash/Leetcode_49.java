package gldailycode.hash;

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

        for (Map.Entry<String,List<Integer>> entry : hashMap.entrySet()) {
            List<String> tempList = new ArrayList<>();
            for (int index = 0; index < entry.getValue().size(); index++) {
                tempList.add(strs[entry.getValue().get(index)]);
            }
            resultList.add(tempList);
        }

        return resultList;
    }
    
}
