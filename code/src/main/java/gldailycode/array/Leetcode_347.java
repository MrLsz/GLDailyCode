package gldailycode.array;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Leetcode_347 {
// 给你一个整数数组 nums 和一个整数 k ，请你返回其中出现频率前 k 高的元素。你可以按 任意顺序 返回答案。
// 示例 1：
// 输入：nums = [1,1,1,2,2,3], k = 2
// 输出：[1,2]

    public int[] topKFrequent(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return null;
        }

        HashMap<Integer, Integer> dataMap = new HashMap<>();
        for (int index = 0; index < nums.length; index++) {
            dataMap.put(nums[index], dataMap.getOrDefault(nums[index],  0) + 1);
        }

        PriorityQueue<int[]> priorityQueue = new PriorityQueue<>(new Comparator<int[]>() { 
            public int compare(int[] a, int[] b) {
                return a[1] - b[1];
            }
        });


        for (Map.Entry<Integer, Integer> entry : dataMap.entrySet()) {
            if (priorityQueue.size() < k) {
                priorityQueue.offer(new int[]{entry.getKey(), entry.getValue()});
            } else {
                if (priorityQueue.peek()[1] < entry.getValue()) {
                    priorityQueue.poll();
                    priorityQueue.offer(new int[]{entry.getKey(), entry.getValue()});
                }
            }
        }

        int[] resultArray = new int[k];
        int priorityQueueSize = priorityQueue.size();
        for (int index = 0; index < k && index < priorityQueueSize; index++) {
            resultArray[index] = priorityQueue.poll()[0];
        }

        return resultArray;
    }
}
