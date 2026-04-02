class Solution {

    boolean isValid(String s) {
        char[] stack = new char[s.length()];
        int top = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // push opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                top++;
                stack[top] = ch;
            }
            // check closing brackets
            else if (ch == ')' || ch == '}' || ch == ']') {
                if (top == -1) return false; // stack empty
                char open = stack[top];
                if ((ch == ')' && open != '(') ||
                    (ch == '}' && open != '{') ||
                    (ch == ']' && open != '[')) {
                    return false; // mismatch
                }
                top--; // pop
            }
        }

        return top == -1;
    }
}
