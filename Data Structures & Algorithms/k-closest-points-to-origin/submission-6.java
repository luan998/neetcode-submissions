class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int L = 0;
        int R = points.length-1;
        int pivot = points.length;
        while(pivot!= k) {
            pivot = partition(points, L, R);
            if(pivot < k){
                L = pivot + 1;
            } else {
                R = pivot -1;
            }
        }

        int[][] result = new int[k][2];
        System.arraycopy(points, 0, result, 0, k);
        return result;
    }

    private static int partition(int[][] points, int low, int high) {
        int pivotIdx = high;
        int pivotDist = calculate(points[pivotIdx]);
        int i = low;
        for(int j = low; j<high; j++) {
            if(calculate(points[j]) <= pivotDist){
                int[] temp = points[i];
                points[i] = points[j];
                points[j] = temp;
                i++;
            }
        }

        int[] temp = points[i];
        points[i] = points[high];
        points[high] = temp;

        return i;
    }

    private static int calculate(int[] point){
        return point[0] * point[0] + point[1] * point[1];
    }
}
