class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length-1;
        int first = -1;
        int second = -1;
        int low = 0 ;
        int high = n;
        while(low<=high){
            int mid = low + (high -low)/2;
            if(nums[mid] == target){
                first = mid;
                high = mid-1;
            }
            else if(nums[mid] > target){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
         if (first == -1) {
            return new int[]{-1, -1};
        }
        low = first +1 ;
        high = n;
        second = first;
        while(low <= high){
            int mid= low+(high-low)/2;
            if(nums[mid] == target){
                second = mid;
                low = mid+1;
            }
            else if(nums[mid] > target){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
       
        return new int[]{first , second};
    }
}