class Solution {
    public int distanceTraveled(int mainTank, int additionalTank) {

        int distance =0;

        while(mainTank>=5){

            mainTank = mainTank -5;

            if(additionalTank>0){
                additionalTank=additionalTank-1;
                mainTank=mainTank+1;

            }

            distance = distance + 10*5;
        }

        if(mainTank>0){
            distance = distance + mainTank*10;
        }

        return distance;

        // int possibleTransfers = (mainTank - 1) / 4;
        // int availableFuel = additionalTank;

        // int actualTransfers = Math.min(possibleTransfers, availableFuel);

        // return (mainTank+actualTransfers)*10;



    }
}