class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = Arrays.stream(piles).max().getAsInt();
        int res = r;


        while(l <= r){
            int media = (l+r) /2;
            int totalMax = 0;
            
            for(int pile: piles){
                totalMax += Math.ceil((double) pile / media);
            }
            if(totalMax <= h){
                res = media;
                r = media -1;
            } else {
                l = media + 1;
            }
        }
        return res;
    }
}
