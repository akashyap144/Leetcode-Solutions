class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
       
       int totalgas=0;
       int totalcost=0;
        for(int j=0;j<gas.length;j++){
            totalgas+=gas[j];
        }
         for(int k=0;k<cost.length;k++){
             totalcost+=cost[k];
        }
       if(totalgas<totalcost) {
        return-1;
       }
       else{
        int start=0;
        int tank=0;
        for(int i=0;i<gas.length;i++){
            tank+=gas[i]-cost[i];
            if (tank<0){
                start=i+1;
                tank=0;
            }
        }
        return start;
       }
    }
}
