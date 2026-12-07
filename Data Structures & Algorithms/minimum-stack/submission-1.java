class MinStack {
    private Deque<Integer> stack;
    private Deque<Integer> minStack;

    public MinStack() {
        this.stack = new ArrayDeque<>();
        this.minStack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        stack.addFirst(val);
        int min = minStack.isEmpty() ? val : Math.min(val, minStack.peekFirst());
        minStack.addFirst(min);
    }
    
    public void pop() {
        stack.pop();
        minStack.pop();
    }
    
    public int top() {
        return stack.peekFirst();   
    }
    
    public int getMin() {
        return minStack.peekFirst();
    }
}
