class Solution {
    public int distanceTraveled(int mainTank, int additionalTank) {
        if(mainTank < 5){
            return mainTank*10;
        }
        int i = 0;
        while(mainTank < 0){
            if(i == 5){
                mainTank++;
                additionalTank--;
            }
            mainTank--;
            i++;
        }

        int distance = (mainTank + Math.min(additionalTank, (mainTank - 1) / 4)) * 10;
        return distance;
    }
}