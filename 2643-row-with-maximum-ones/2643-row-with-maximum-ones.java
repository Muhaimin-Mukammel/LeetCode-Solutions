class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int ones = 0;
        int minIndex = 0;

        for(int i = 0 ; i < mat.length; i++){
            int count = 0;
            for(int j = 0 ; j < mat[0].length; j++){
                count += mat[i][j];
            }

            if(count > ones){
                ones = count;
                minIndex = i;
            }
        }
        
       return new int[]{minIndex, ones};
    }
}