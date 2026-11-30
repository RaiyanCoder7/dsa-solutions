class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();
        for(int curr : asteroids) {
            boolean alive = true;
            while(alive && !stack.isEmpty() && stack.peek() > 0 && curr < 0) {
                int top = stack.peek();
                int incomingSize = -curr;
                if(top < incomingSize) {
                    stack.pop();
                } else if(top == incomingSize) {
                    stack.pop();
                    alive = false;
                } else {
                    alive = false;
                }
            }
            if(alive) {
                stack.push(curr);
            }
        }
        int[] res = new int[stack.size()];
        for(int i = res.length - 1; i >= 0; i--) {
            res[i] = stack.pop();
        }
        return res;
    }
}