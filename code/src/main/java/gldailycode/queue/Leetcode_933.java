package gldailycode.queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class Leetcode_933 {
    private Deque<Integer> queue;

    public Leetcode_933() {
        queue = new ArrayDeque<>();
    }
    
    public int ping(int t) {

        queue.add(t);
        while (!queue.isEmpty() && queue.peek() < t - 3000) {
            queue.poll();
        }

        return queue.size();
    }
}
