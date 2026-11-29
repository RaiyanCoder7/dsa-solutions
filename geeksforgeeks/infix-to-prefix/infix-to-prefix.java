class Solution {
    private static int prec(char ch) {
        return (ch == '^') ? 3 : (ch == '*' || ch == '/') ? 2 : (ch == '+' || ch == '-') ? 1 : -1;
    }

    private static String flipReverse(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            sb.append(c == '(' ? ')' : c == ')' ? '(' : c);
        }
        return sb.toString();
    }

    static String infixToPrefix(String s) {
        String rev = flipReverse(s);
        StringBuilder out = new StringBuilder(s.length());
        Deque<Character> st = new ArrayDeque<>();

        for (char ch : rev.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                out.append(ch);
            } else if (ch == '(') {
                st.push(ch);
            } else if (ch == ')') {
                while (!st.isEmpty() && st.peek() != '(') out.append(st.pop());
                if (!st.isEmpty()) st.pop();
            } else {
                while (!st.isEmpty() && st.peek() != '(' &&
                      (prec(st.peek()) > prec(ch) || (prec(st.peek()) == prec(ch) && ch == '^'))) {
                    out.append(st.pop());
                }
                st.push(ch);
            }
        }

        while (!st.isEmpty()) out.append(st.pop());
        return out.reverse().toString();
    }
}