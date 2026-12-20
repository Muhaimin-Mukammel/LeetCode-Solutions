class Solution {
    public boolean checkOnesSegment(String s) {
        int count1 = 0;
        int count2 = 0;
        int n = s.length();

        if(n == 1){
            return s.charAt(0) == '1';
        }

        for(int i = 0; i < n; i++){
            if(s.charAt(i) == '0'){
                count1++;
            } if(s.charAt(i) == '1' && count1 > 0){
                return false;
            }
        }

        return true;
    }
}