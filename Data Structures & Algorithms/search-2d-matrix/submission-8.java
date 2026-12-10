class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if(matrix == null || matrix .length == 0 || matrix[0].length == 0) {
            return false;
        }

        int l = 0;
        int r = matrix.length -1;
        int lastCol = matrix[0].length - 1;

        while(l<=r){
            int mid = l + (r-l)/2;

            if(target > matrix[mid][lastCol]){
                l = mid+1;
            } else if(target < matrix[mid][0]){
                r = mid-1;
            } else{

                int l1 = 0;
                int r1 = matrix[0].length-1;


                while(l1<=r1) {
                    int mid1 = l1 + (r1 - l1)/2;

                    if(target > matrix[mid][mid1]){
                        l1 = mid1+1;
                    } else if(target < matrix[mid][mid1]) {
                        r1 = mid1-1;
                    } else {
                        return true;
                    }
                }

                return false;
            }
        }
        return false;
    }
}
