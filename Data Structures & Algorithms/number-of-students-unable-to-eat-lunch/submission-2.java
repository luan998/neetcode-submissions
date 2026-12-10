class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int n = students.length;
        int res = n;

        int[] studCount = new int[2];

        for(int i = 0; i < n; i++){
            studCount[students[i]]++;
        }

        for(int i = 0; i < n; i++){
            if(studCount[sandwiches[i]] > 0){
                res--;
                studCount[sandwiches[i]]--;
            } else{
                break;
            }
        }

        return res;
    }
}