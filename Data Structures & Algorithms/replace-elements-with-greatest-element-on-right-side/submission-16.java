class Solution {
    public int[] replaceElements(int[] arr) {
        int biggest = -1;
        int currentBig;
        for(int i = arr.length-1; i>=0; i--){
            currentBig = biggest;
            if(arr[i]>= biggest){
                biggest = arr[i];
            }
            arr[i] = currentBig;
        }
        return arr;
    }
}