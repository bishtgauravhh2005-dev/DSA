class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length - 1;
        if(n == 0){
            if(nums[n] == target){
                return n;
            }
            else{
                return -1;
            }
        }
        int low = 0 ;
        int high = n;
        while(low<=high){
            int mid = low + (high - low)/2;
            if(nums[mid] == target){
                return mid;
            }
            if(nums[mid]>target){
                if(nums[high] < nums[mid] && nums[high]>=target){
                    low = mid +1;
                }
                else{
                    high = mid -1;
                }
            }
            else {
                if(nums[low] > nums[mid] && nums[low] <= target){
                    high = mid -1;
                }
                else{
                    low = mid+1;
                }
            }
        }
    return -1;
    }
}