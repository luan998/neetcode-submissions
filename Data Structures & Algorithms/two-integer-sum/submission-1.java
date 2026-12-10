class Solution {
    public int[] twoSum(int[] nums, int target) {
       Map<Integer, Integer> map = new HashMap<>();
       int[] sum = new int[2];

       for(int i = 0; i<nums.length;i++){
        int rest = target - nums[i];
        if(map.containsKey(rest)){
            sum[0] = map.get(rest);
            sum[1] = i;
            break;
        }
        map.put(nums[i], i);
       }
       return sum;
    }
}
