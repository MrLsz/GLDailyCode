package gldailycode.array;

import java.util.PriorityQueue;

public class Leetcode_703 {
     
}


class KthLargest {

    private int k;
    private PriorityQueue<Integer> queue;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        queue = new PriorityQueue<>(k);

        for (int index = 0; index < nums.length; index++) {
            add(nums[index]);
        }
    }
    
    public int add(int val) {
        queue.offer(val);

        if (queue.size() > k) {
            queue.poll();
        }

        return queue.peek();
    }
}