class Solution {
    public String reorderSpaces(String text) {
        StringBuilder sb = new StringBuilder(text);
        int spaceCount = 0;

        for(int i = 0; i < sb.length(); i++){
            if(sb.charAt(i) == ' '){
                spaceCount++;
            }
        }

        String[] words = text.trim().split("\\s+");

        int wordCount = words.length;
        int shouldSpaceCount = 0;
        if(wordCount > 1){
            shouldSpaceCount = spaceCount / (wordCount - 1);
        } else if(wordCount == 1){
            return String.join("", words) + " ".repeat(spaceCount);
        }

        int remainder = spaceCount - shouldSpaceCount*(wordCount-1);

        return String.join(" ".repeat(shouldSpaceCount), words) + " ".repeat(remainder);
    }
}