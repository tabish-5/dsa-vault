package StriverATZ.StackQueues.hard;

import java.util.Stack;

public class MinStack {
    class MinnStack {

        Stack<Integer> primary;
        Stack<Integer> secondary;

        public MinnStack() {
            primary = new Stack<>();
            secondary = new Stack<>();
        }

        public void push(int val) {
            if(primary.isEmpty() || val <= secondary.peek()){
                secondary.push(val);
            }
            primary.push(val);
        }

        public void pop() {
            int curr = primary.pop();
            if (secondary.peek() == curr) {
                secondary.pop();
            }
        }

        public int top() {
            return primary.peek();
        }

        public int getMin() {
            return secondary.peek();
        }
    }
    /**
     * Your MinStack object will be instantiated and called as such:
     * MinStack obj = new MinStack();
     * obj.push(val);
     * obj.pop();
     * int param_3 = obj.top();
     * int param_4 = obj.getMin();
     */
}
