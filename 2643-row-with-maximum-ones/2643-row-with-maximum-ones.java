class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
       return solution(mat);
    }

    private int[] solution(int[][] matrix){
        // key -> index, value -> number of ones
        Map<Integer, Integer> map = new HashMap<>();
        int maxVal = 0;
        int currVal = 0;
        for(int i = 0 ; i < matrix.length; i++){
            map.put(i, 0);
            for(int j = 0; j < matrix[0].length; j++){
                // Something that calculates number of one's per index array
                if(matrix[i][j] == 1){
                    map.put(i, map.getOrDefault(i, 0) + 1);
                    currVal = map.getOrDefault(i, 0);
                }
                // finding the largest number of one's in a array in matrix
                if(currVal > maxVal){
                    maxVal = currVal;
                }
            }
        }

        // Iterate to find the smalles key which holds the bigest value
        Integer minKey = null;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() == maxVal){
                if(minKey == null|| entry.getKey() < minKey){
                    minKey = entry.getKey();
                }
            }
        }

        return new int[]{minKey, maxVal};
    }
}