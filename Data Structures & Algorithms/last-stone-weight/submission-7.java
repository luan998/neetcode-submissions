class Solution {
    PriorityQueue<Integer> heap;
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue(Comparator.reverseOrder());
        for(int s: stones){
            heap.offer(s);
        }
        while(heap.size()>1){
            int n1 = heap.poll();
            int n2 = heap.poll();
            heap.offer(Math.abs(n1 - n2));
        }

        return heap.poll();
    }
}
