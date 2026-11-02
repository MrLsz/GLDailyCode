package gldailycode.array;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_120 {
// 2
// 3 4
// 6 5 7
// 4 1 8 3

    public int minimumTotal(List<List<Integer>> triangle) {
        List<Integer> recordList = new ArrayList<>();
        for (int index = 1; index < triangle.size(); index++) {
            recordList.clear();
            recordList.addAll(triangle.get(index - 1));

            List<Integer> curList = triangle.get(index);
            for (int innerIndex = 0; innerIndex < curList.size(); innerIndex++) {

                int curValue = curList.get(innerIndex);
                if (innerIndex == 0) {
                    curList.set(innerIndex, recordList.get(0) + curValue);
                } else {
                    int lastLeftValue = recordList.get(innerIndex - 1);
                    int lastSamePosValue = Integer.MAX_VALUE;
                    if (recordList.size() > innerIndex) {
                        lastSamePosValue = recordList.get(innerIndex);
                    }

                    curList.set(innerIndex, curValue + Math.min(lastLeftValue, lastSamePosValue));
                }
            }
        }

        int resultValue = Integer.MAX_VALUE;
        for (int num : triangle.get(triangle.size() - 1)) {
            resultValue = Math.min(resultValue, num);
        }

        return resultValue;
    }
}
