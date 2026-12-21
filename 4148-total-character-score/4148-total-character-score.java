class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        // freq count -> subtract from freq -> return the total subructed amount

        HashMap<Character, Integer> freq = new HashMap<>();

        for(char ch : word.toCharArray()){
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        int totalSub = 0;

        for(int i = 0; i < limits.length; i++){
            int subAmount = limits[i];
            if(freq.containsKey(chars.charAt(i))){
                if(freq.get(chars.charAt(i)) < subAmount){
                    totalSub = totalSub + freq.get(chars.charAt(i));
                    freq.put(chars.charAt(i), 0);
                }else{
                    totalSub = totalSub + subAmount;
                    freq.put(chars.charAt(i), freq.get(chars.charAt(i)) - subAmount);
                }
            }
        }

        return totalSub;
    }
}