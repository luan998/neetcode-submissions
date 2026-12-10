class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int cont = 0;
        int contFinal = 0;
        for (int num : nums) {
            if(num == 1){
                cont++;
                if(cont>contFinal) {
                    contFinal = cont;
                }
            } else {
                cont = 0;
            }
        }
       return contFinal;
    }
}