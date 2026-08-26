package gldailycode.array;

public class Leetcode_88 {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int targetIndex = nums1.length - 1;
        int mIndex = m - 1;
        int nIndex = n - 1;
        while(nIndex >= 0 && mIndex >= 0) {
            if (nums1[mIndex] > nums2[nIndex]) {
                nums1[targetIndex--] = nums1[mIndex--];

            } else {
                nums1[targetIndex--] = nums2[nIndex--];
            }
        }

        while(nIndex >= 0) {
            nums1[targetIndex--] = nums2[nIndex--];
        }
    }
}
