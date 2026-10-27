package gldailycode.string;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Leetcode_438 {
    public List<Integer> findAnagrams(String s, String p) {
        if (s == null || s.isEmpty() || p == null || p.isEmpty() || s.length() < p.length()) {
            return new ArrayList<>();
        }

        List<Integer> resultList = new ArrayList<>();
    
        int[] pCountArray = new int[26];
        for (int index = 0; index < p.length(); index++) {
            pCountArray[p.charAt(index) - 'a']++;
        }


        int[] sCountArray = new int[26];
        for (int index = 0; index < p.length(); index++) {
            sCountArray[s.charAt(index) - 'a']++;
        }

        if (Arrays.equals(pCountArray, sCountArray)) {
            resultList.add(0);
        }

        for (int index = p.length(); index < s.length(); index++) {
            sCountArray[s.charAt(index - p.length()) - 'a']--;
            sCountArray[s.charAt(index) - 'a']++;
           if (Arrays.equals(pCountArray, sCountArray)) {
                resultList.add(index - p.length() + 1);
           }
        }

        return resultList;
    }
}
