class Solution {
    public static ArrayList<Integer> prevSmaller(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>(arr.length);
        Deque<Integer> stack = new ArrayDeque<>();
        for(int curr : arr) {
            while(!stack.isEmpty() && stack.peek() >= curr) {
                stack.pop();
            }
            ans.add(stack.isEmpty() ? -1 : stack.peek());
            stack.push(curr);
        }
        return ans;
    }
}