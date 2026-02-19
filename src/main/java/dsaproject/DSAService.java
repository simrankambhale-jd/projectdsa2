package dsaproject;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@Service
public class DSAService {

    private List<Integer> stack = new ArrayList<>();
    private Queue<Integer> queue = new LinkedList<>();

    // STACK METHODS

    //Adding elements in stack
    public void pushStack(int value) {
        stack.add(value);
    }

    //Removing elements from stack
    public void popStack() {
        if (!stack.isEmpty()) {
            stack.remove(stack.size() - 1);
        }
    }

    //Display stack
    public List<Integer> getStack() {
        // stack should show top first
        List<Integer> reversed = new ArrayList<>();
        for (int i = stack.size() - 1; i >= 0; i--) {
            reversed.add(stack.get(i));
        }
        return reversed;
    }

    // QUEUE METHODS

    //Adding elements in queue
    public void enqueue(int value) {
        queue.add(value);
    }

    //Removing elements from queue
    public void dequeue() {
        if (!queue.isEmpty()) {
            queue.poll();
        }
    }

    //Display queue
    public List<Integer> getQueue() {
        return new ArrayList<>(queue);
    }
}

