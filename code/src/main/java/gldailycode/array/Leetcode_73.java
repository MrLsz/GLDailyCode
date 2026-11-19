package gldailycode.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Leetcode_73 {
    public void setZeroes(int[][] matrix) {
        Set<Integer> recordSet = new HashSet<>();
        for (int outIndex = 0; outIndex < matrix.length; outIndex++) {
            boolean needResetFlag = false;
            for (int innerIndex = 0; innerIndex < matrix[0].length; innerIndex++) {
                if (matrix[outIndex][innerIndex] == 0) {
                    needResetFlag = true;
                    recordSet.add(innerIndex);
                }
            }

            if (needResetFlag) {
                Arrays.fill(matrix[outIndex], 0);
            }
        }

        for (int targetIndex : recordSet) {
            for (int index = 0; index < matrix.length; index++) {
                matrix[index][targetIndex] = 0;
            }
        }
    }
}
