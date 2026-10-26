package gldailycode.stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class Leetcode_496 {
// 输入：nums1 = [4,1,2], nums2 = [1,3,4,2].
// 输出：[-1,3,-1]
// 解释：nums1 中每个值的下一个更大元素如下所述：
// - 4 ，用加粗斜体标识，nums2 = [1,3,4,2]。不存在下一个更大元素，所以答案是 -1 。
// - 1 ，用加粗斜体标识，nums2 = [1,3,4,2]。下一个更大元素是 3 。
// - 2 ，用加粗斜体标识，nums2 = [1,3,4,2]。不存在下一个更大元素，所以答案是 -1 。

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> dataMap = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();


        for (int index = nums2.length - 1; index >= 0; index--) {
            while (!stack.isEmpty() && stack.peek() <= nums2[index]) {
                stack.pop();
            }

            if (!stack.isEmpty()) {
                dataMap.put(nums2[index], stack.peek());
            } else {
                dataMap.put(nums2[index], -1);
            }
            stack.push(nums2[index]);
        }

        int[] resultArray = new int[nums1.length];
        for (int index = 0; index < nums1.length; index++) {
            resultArray[index] = dataMap.get(nums1[index]);
        }

        return resultArray;
    }
}
