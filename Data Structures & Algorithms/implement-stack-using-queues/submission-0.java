class MyStack {
  
    Queue<Integer> queue1;
    
    public MyStack() {
    this.queue1 = new ArrayDeque<>();
    
    }
    
    public void push(int x) {
     int size = queue1.size();
queue1.add(x);
    for (int i = 0; i < size; i++) {
        
        int oldHead = queue1.poll();
        queue1.add(oldHead);
        }
    }
    
    public int pop() {
        return queue1.remove();
    }
    
    public int top() {
        return queue1.element();
    }
    
    public boolean empty() {
        return queue1.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */