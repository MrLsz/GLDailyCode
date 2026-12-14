package gldailycode.heap;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Leetcode_347 {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            countMap.merge(num, 1, Integer::sum);
        }

        // 小顶堆按频次排序，只保留频次最高的 k 个元素
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            if (heap.size() < k) {
                heap.offer(new int[]{entry.getKey(), entry.getValue()});
            } else if (entry.getValue() > heap.peek()[1]) {
                heap.poll();
                heap.offer(new int[]{entry.getKey(), entry.getValue()});
            }
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = heap.poll()[0];
        }
        return result;
    }
}
