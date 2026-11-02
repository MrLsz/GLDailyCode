package gldailycode.binary_search;

public class Leetcode_278 {
    public int firstBadVersion(int n) {
        int leftNumber = 1;
        int rightNumber = n;

        while (leftNumber <= rightNumber) {
            int midNumber = leftNumber + (rightNumber - leftNumber) / 2;
            if (isBadVersion(midNumber)) {
                if (n == 1 || !isBadVersion(midNumber - 1)) {
                    return midNumber;
                } else {
                    rightNumber = midNumber - 1;
                }
            } else {
                leftNumber = midNumber + 1;
            }
        }

        return -1;

    }

    public boolean isBadVersion(int n) {
        return n == 3;
    }



}
