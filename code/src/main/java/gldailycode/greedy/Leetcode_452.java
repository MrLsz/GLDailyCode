package gldailycode.greedy;

import java.util.Arrays;
import java.util.Comparator;

public class Leetcode_452 {
    public int findMinArrowShots(int[][] points) {
        if (points == null || points.length == 0) {
            return 0;
        }

        // 整体按升序排列
        Arrays.sort(points, (a, b) -> {
            if (a[1] != b[1]) {
                return a[1] - b[1];
            } else {
                return a[0] - b[0];
            }
        });


        int resultCount = 1;
        int validValue = points[0][1];
        for (int index = 1; index < points.length; index++) {
            if (validValue >= points[index][0] && validValue <= points[index][1]) {
                continue;
            } else {
                resultCount++;
                validValue = points[index][1];
            }
        }

        return resultCount;
    }
}
