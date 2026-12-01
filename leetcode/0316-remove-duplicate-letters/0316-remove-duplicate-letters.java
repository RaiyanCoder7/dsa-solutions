class Solution {
    public String removeDuplicateLetters(String s) {
        int n = s.length();
        int[] lastIndex = new int[26];
        boolean[] seen = new boolean[26];
        for(int i = 0; i < n; i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }
        StringBuilder stack = new StringBuilder();
        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int idx = ch - 'a';
            if(seen[idx]) {
                continue;
            }
            while(stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                if(top > ch && lastIndex[top - 'a'] > i) {
                    seen[top - 'a'] = false;
                    stack.deleteCharAt(stack.length() - 1);
                } else {
                    break;
                }
            }
            stack.append(ch);
            seen[idx] = true;
        }
        return stack.toString();
    }
}