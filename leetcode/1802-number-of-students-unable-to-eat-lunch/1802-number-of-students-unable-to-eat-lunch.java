class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int zeroCount = 0;
        int oneCount = 0;
        for(int pref : students) {
            if(pref == 0) {
                zeroCount++;
            } else {
                oneCount++;
            }
        }
        for(int sandwich : sandwiches) {
            if(sandwich == 0) {
                if(zeroCount == 0) {
                    break;
                }
                zeroCount--;
            } else {
                if(oneCount == 0) {
                    break;
                }
                oneCount--;
            }
        }
        return zeroCount + oneCount;
    }
}