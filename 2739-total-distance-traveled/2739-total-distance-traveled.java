class Solution {
    public int distanceTraveled(int mainTank, int additionalTank) {
        if(mainTank < 5){
            return mainTank*10;
        }
        

        int distance = (mainTank + Math.min(additionalTank, (mainTank - 1) / 4)) * 10;
        return distance;
    }
}