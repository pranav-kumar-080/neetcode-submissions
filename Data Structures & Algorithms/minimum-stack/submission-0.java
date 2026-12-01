class MinStack {
    Stack <Integer> s1,s2;
    public MinStack() {
        s1 = new Stack<>();
        s2 = new Stack<>();
    }
    
    public void push(int val) {
        s1.push(val);
        if(s2.isEmpty()){
            s2.push(val);
        }
        else{
        int v = s2.peek();
        s2.push(Math.min(val,v));
        }
    }
    
    public void pop() {
        s2.pop();
        s1.pop();
    }
    
    public int top() {
        return s1.peek();
    }
    
    public int getMin() {
        return s2.peek();
    }
}
