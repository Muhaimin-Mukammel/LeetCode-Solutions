class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }
        for(int num : numSet){
            int rev = reverse(num);
            if(!numSet.contains(rev)){
                return num;
            }
        }

        return -1;
    }

    private int reverse(int num){
        char[] ch = Integer.toString(num).toCharArray();
        if(ch.length <= 1){
            return num;
        }
        int n = ch.length;
        for(int i = 0 ; i < n/2; i++){
            char temp = ch[i];
            ch[i] = ch[n-1-i];
            ch[n-1-i] = temp;
        }

        int reverseNum = Integer.parseInt(new String(ch));
        return reverseNum;
    }
}