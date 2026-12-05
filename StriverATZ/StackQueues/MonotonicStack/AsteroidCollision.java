package StriverATZ.StackQueues.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Deque;

public class AsteroidCollision {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();
        int idx = 0, temp;
        boolean check;
        while (idx < asteroids.length) {
            temp = asteroids[idx];
            if (st.isEmpty() || temp > 0 || st.peek() < 0) {
                st.push(temp);
            }else{
                check = true;
                while (!st.isEmpty()) {
                    if (st.peek() < 0) {
                        st.push(temp);
                        break;
                    }else if (st.peek() + temp < 0) {
                        st.pop();
                    }else if (st.peek() + temp == 0) {
                        st.pop();
                        check = false;
                        break;
                    }else{
                        break;
                    }
                }
                if (st.isEmpty() && check) {
                    st.push(temp);
                }
            }
            idx++;
        }

        int[] res = new int[st.size()];
        idx = st.size() -1;
        while (st.size() > 0) {
            res[idx] = st.pop();
            idx--;
        }
        return res;
    }
}
