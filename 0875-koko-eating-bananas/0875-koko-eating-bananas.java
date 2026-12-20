class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        int ans = 0;
        for(int pile : piles){
            ans = Math.max(ans , pile);
        }
        high = ans;
        
        while(low<= high){
            int mid = low+(high - low)/2;
            long hr = 0;
            for(int pile : piles){
                hr += (long)Math.ceil((double)pile/mid);
            }
            if(hr <=h){
                ans = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
    return ans;
    }
}