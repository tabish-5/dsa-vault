package StriverATZ.StackQueues.Implementation;

import java.util.LinkedList;
import java.util.Queue;

public class ImplementStackusingQueues {
    Queue<Integer> q1;
    Queue<Integer> q2;

    public ImplementStackusingQueues() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    public void push(int x) {
        if (q1.isEmpty() && q2.isEmpty()) {
            q1.add(x);
        } else if (q1.isEmpty()) {
            q1.add(x);
            while (!q2.isEmpty()) {
                q1.add(q2.remove());
            }
        } else if (q2.isEmpty()) {
            q2.add(x);
            while (!q1.isEmpty()) {
                q2.add(q1.remove());
            }
        }
    }

    public int pop() {
        if (q1.isEmpty()) {
            return q2.remove();
        }
        return q1.remove();
    }

    public int top() {
        if (q1.isEmpty()) {
            return q2.peek();
        }
        return q1.peek();

    }

    public boolean empty() {
        if (q1.isEmpty() && q2.isEmpty()) {
            return true;
        }
        return false;
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */