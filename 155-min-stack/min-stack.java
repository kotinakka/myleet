class MinStack {
    long min;
    Stack<Long> stack;

    public MinStack() {
        stack=new Stack<>();
        
        
    }
    
    public void push(long value) {

        if(stack.isEmpty()){
            stack.push(value);
            min =value;
        }
        else if(value<min){
            stack.push(2L*value-min);
            min=value;
        }
        else{
            stack.push(value);
        }
    }
    
    public void pop() {
        long popped=stack.pop();
        if(popped<min){
            min=2*min-popped;
        }
        
    }
    
    public int top() {
        long curtop=stack.peek();
        return (curtop<min)?(int)min:(int) curtop;
        
    }
    
    public int getMin() {
        
        return (int)min;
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