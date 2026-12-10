class Solution {
    public void sortColors(int[] nums) {
        int[] count = {0,0,0};

        for (int num : nums) {
            count[num]++;
        }

        int i = 0;
        for(int j = 0; j < count.length;j++){
            for(int n = 0; n < count[j]; n++) {
                nums[i] = j;
                i++;
            }
        }
        
    }
}