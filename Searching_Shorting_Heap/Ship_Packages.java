class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0, high = 0;
        for (int w : weights) {
            low = Math.max(low, w); 
            high += w;             
        }
        
        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isFeasible(weights, days, mid)) {
                ans = mid;          
                high = mid - 1;
            } else {
                low = mid + 1;      
            }
        }
        return ans;
    }
    
    private boolean isFeasible(int[] weights, int days, int capacity) {
        int currentDays = 1;
        int currentWeight = 0;
        
        for (int w : weights) {
            if (currentWeight + w > capacity) {
                currentDays++;
                currentWeight = w;
            } else {
                currentWeight += w;
            }
        }
        
        return currentDays <= days;
    }
}
