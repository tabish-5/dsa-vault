package StriverATZ.StackQueues.MonotonicStack;

import java.util.Stack;

public class RemoveKDigits {
    public String removeKdigits(String num, int k) {
        int idx = 1, n = num.length(), kk = k;
        if (n == k) return "0";
        Stack<Character> st = new Stack<>();
        char ch;
        st.push(num.charAt(0));

        while(n > idx){
            ch = num.charAt(idx);
            while (kk > 0 && !st.isEmpty() && ch < st.peek()) {
                st.pop();
                kk--;
            }
            st.push(ch);
            idx++;
        }

        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            ch = st.pop();
            sb.insert(0, ch);
        }
        
        if (sb.length() > n - k) {
            sb = new StringBuilder(sb.substring(0, n -k));
        }
        
        while (sb.length() >1 && sb.charAt(0) == '0') {
            sb.deleteCharAt(0);
        }
        
        return sb.toString();
    }
}
