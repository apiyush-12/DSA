class MinStack {
    Stack<Integer> stack = new Stack<>();
    Stack<Integer> cache = new Stack<>();
    public MinStack() {
        
    }
    
    public void push(int value) {
        stack.push(value);
        if(cache.isEmpty()){
            cache.push(value);
            return;
        }
        Integer min = cache.peek();
        if(min > value){
            cache.push(value);
        }else{
            cache.push(min);
        }
    }
    
    public void pop() {
        cache.pop();
        stack.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return cache.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */