package gldailycode.array;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_54 {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length - 1;
        int n = matrix[0].length - 1;

        int top = 0;
        int bottom = m;
        int left = 0;
        int right = n;

        List<Integer> resultList = new ArrayList<>();
        while (top <= bottom && left <= right) {
            for (int index = left; index <= right; index++) {
                resultList.add(matrix[top][index]);
            }
            top++;

            for (int index = top; index <= bottom; index++) {
                resultList.add(matrix[index][right]);
            }
            right--;

            if (top <= bottom) {
                for (int index = right; index >= left; index--) {
                resultList.add(matrix[bottom][index]);
            }

                bottom--;
            }
            
            if (left <= right) {
                for (int index = bottom; index >= top; index--) {
                    resultList.add(matrix[index][left]);
                }
                left++;
            }
        }

        return resultList;
    }
}
