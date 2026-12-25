class MedianFinder {
    PriorityQueue<Integer> min;
    PriorityQueue<Integer> max;
    int c=0;
    public MedianFinder() {
        min=new PriorityQueue<>();
        max=new PriorityQueue<>((a,b)->{
            return b-a;
        });
    }
    
    public void addNum(int num) {
        c++;
        if(c%2==0){
            min.offer(num);
        }
        else max.offer(num);
        if(min.size()>0 && max.size()>0 && max.peek()>min.peek()){
            int sw=max.poll();
            max.offer(min.poll());
            min.offer(sw);
        }
    }
    
    public double findMedian() {
        if(c%2==1) return max.peek()*1.0;
        return (min.peek()+max.peek())/2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
