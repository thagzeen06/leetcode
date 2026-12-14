class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st = new ArrayDeque<>();
        for (String tk : tokens) {
            switch (tk) {
                case "+":
                    st.push(st.pop() + st.pop());
                    break;
                case "-":
                    int right = st.pop();
                    int left = st.pop();

                    st.push(left - right);
                    break;
                case "*":
                    st.push(st.pop() * st.pop());
                    break;
                case "/":
                    int rg = st.pop();
                    int lf = st.pop();
                    st.push(lf / rg);
                    break;
                 default:
        st.push(Integer.parseInt(tk));
            }
        }
        return st.pop();
    }
}