class Solution {
    public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
        int curr = 1;
        int prev = 0;
        for(int i = 1; i < nums.size(); i++){
            if(nums.get(i) > nums.get(i-1)){
                curr++;
            } else{
                prev = curr;
                curr = 1;
            }
            if (curr >= 2 * k || (prev >= k && curr >= k)) {
                return true;
            }
        }

        return k == 1 && nums.size() >= 2;
    }
}