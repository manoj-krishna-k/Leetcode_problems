class RecentCounter {
    List<Long>list=new ArrayList<>();

    public RecentCounter() {
        
    }
    
    public int ping(int t) {
        list.add((long)t);
        int count=0;
        for(long x: list){
            if(x>=t-3000 && x<=t)count++;
        }
        return count;
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */