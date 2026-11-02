package gldailycode.array;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_118 {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> resultList = new ArrayList<>();
        if (numRows <= 0) {
            return resultList;
        }

        resultList.add(List.of(1));

        for(int i = 1; i < numRows; i++) {
            List<Integer> prevList = resultList.get(i - 1);
            List<Integer> tempList = new ArrayList<>();
            tempList.add(1);
            resultList.add(tempList);
            for (int j = 1; j < i; j++) {
                tempList.add(prevList.get(j - 1) + prevList.get(j));
            }
            tempList.add(1);
        }

        return resultList;
        
    }
}
