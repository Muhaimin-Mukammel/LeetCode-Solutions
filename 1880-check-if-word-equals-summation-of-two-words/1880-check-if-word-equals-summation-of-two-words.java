class Solution {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        int n1 = integerFromString(firstWord);
        int n2 = integerFromString(secondWord);
        int n3 = integerFromString(targetWord);

        return n1 + n2 == n3;
    }

    private int integerFromString(String str){
        int num = 0;
        for(char ch : str.toCharArray()){
            num = (num * 10) + (ch - 'a');
        }
        return num;
    }
}