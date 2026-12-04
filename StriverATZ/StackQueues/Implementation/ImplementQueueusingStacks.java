package StriverATZ.StackQueues.Implementation;

import java.util.Stack;

public class ImplementQueueusingStacks {
    Stack<Integer> s;
    public ImplementQueueusingStacks() {
        s = new Stack<>();
    }
    
    public void push(int x) {
        if (s.isEmpty()) {
                s.add(x);
                return;
            }
            int curr = (int) s.pop();
            push(x);
            s.add(curr);
    }
    
    public int pop() {
        return s.pop();
    }
    
    public int peek() {
        return s.peek();
    }
    
    public boolean empty() {
        if(s.isEmpty()){
            return true;
        }
        return false;
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */
