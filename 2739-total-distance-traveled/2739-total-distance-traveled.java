class Solution {
    public int distanceTraveled(int mainTank, int additionalTank) {
        if(mainTank < 5){
            return mainTank*10;
        }

        int i = 0;
        int ans = 0;
        while(mainTank >= 0){
            if(i == 5 && additionalTank > 0){
                mainTank++;
                additionalTank--;
                i = 0;
            }
            mainTank--;
            if(mainTank >= 0){
                ans = ans + 10;
            }
            i++;
        }

        return ans;
    }
}