class StockSpanner {
ArrayList<Integer>spanList;
 int counter=1;
    public StockSpanner() {
        this.spanList = new ArrayList<>();
    }
    
    public int next(int price) {
        counter = 1;
        this.spanList.add(price);
        for(int i = spanList.size()-2; i >= 0; i--){
    if(spanList.get(i) <= price){
        counter++;
    } else {
        break;
    }

       }
       return counter;
       
    }

}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */