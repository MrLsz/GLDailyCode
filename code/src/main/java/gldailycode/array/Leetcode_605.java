package gldailycode.array;

public class Leetcode_605 {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if (n == 0) {
            return true;
        }

        if (flowerbed == null || flowerbed.length == 0) {
            return false;
        }

        for (int index = 0; index < flowerbed.length; index++) {
            if (flowerbed[index] == 0) {
                if ((index == 0 || flowerbed[index - 1] == 0) 
                    && (index == flowerbed.length - 1 || flowerbed[index + 1] == 0)) {
                    flowerbed[index] = 1;
                    n--;
                }

                if (n == 0) {
                    return true;
                }
            }
        }

        return false;
    }
}
