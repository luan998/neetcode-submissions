class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(0,nums, new ArrayList<>(), result);
        return result;
    }

        private void backtrack(int start, int[] nums, List<Integer> currentPath, 
            List<List<Integer>> result) {

            result.add(new ArrayList<>(currentPath));

            for(int i = start; i < nums.length; i++){
                currentPath.add(nums[i]);

                backtrack(i+1, nums, currentPath, result);

                currentPath.remove(currentPath.size()-1);
            }
        }
}
