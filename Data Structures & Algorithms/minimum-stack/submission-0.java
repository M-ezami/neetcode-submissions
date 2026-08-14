class MinStack {
    
    class Node {
    int value;
    int min;

    Node(int value, int min) {
    this.value = value;
    this.min = min;
        }
    }

    ArrayList<Node> list;
    
    public MinStack() {
        this.list = new ArrayList<>();
       
     
    }
    
    public void push(int val) {
        list.add(new Node(val,val));
        Node prevNode;
        Node currentNode;
        if(list.size() > 1){
            prevNode = list.get(list.size()-2);
            currentNode = list.get(list.size()-1);
            if(prevNode.min > val){
                currentNode.min = val;
            }
            if(prevNode.min <val ){
                currentNode.min = prevNode.min;
            }
        }
    }
    
    
    public void pop() {
        list.remove(list.size()-1);
    }
    
    public int top() {
        return list.get(list.size()-1).value;
    }
    
    public int getMin() {
        return list.get(list.size()-1).min;
    }
}

