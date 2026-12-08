class ProductOfNumbers {
    List<Integer>list;

    public ProductOfNumbers() {
        this.list=new ArrayList<>();
    }
    
    public void add(int num) {
        this.list.add(num);
    }
    
    public int getProduct(int k) {
        int n=this.list.size();
        int prod=1;
        for(int i=n-k;i<n;i++){
            prod*=this.list.get(i);
        }
        return prod;
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */