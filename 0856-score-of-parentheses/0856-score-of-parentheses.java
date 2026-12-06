
import java.util.Stack;

class Solution {
    public int scoreOfParentheses(String s) {

        Stack<Integer> st = new Stack<>();
        st.push(0);

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                st.push(0);
            } 
            else {
                int v = st.pop();

                int score = Math.max(2 * v, 1);

                int total = st.pop();
                st.push(total + score);
            }
        }

        return st.pop();
    }
}
