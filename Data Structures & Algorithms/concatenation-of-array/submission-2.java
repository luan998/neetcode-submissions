class Solution {
    public int[] getConcatenation(int[] nums) {
        int length = nums.length;
        int[] doubleNum = new int[length + length];
        for(int i = 0; i < length; i++) {
            doubleNum[i] = nums[i];
            doubleNum[length + i] = nums[i];
        }
        return doubleNum;
    }
}