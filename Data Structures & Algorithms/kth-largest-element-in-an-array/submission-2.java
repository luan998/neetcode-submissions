class Solution {
    public PriorityQueue<Integer> heap;
    int K;
    public int findKthLargest(int[] nums, int k) {
        heap = new PriorityQueue<>();
        K = k;
        for(int num: nums){
            heap.offer(num);
            if(heap.size()>K){
                heap.poll();
            }
        }
        return heap.peek();
    }
}
