class Solution {
    public int findMin(int[] nums) {
        int l=0,h=nums.length-1,mid;
        int mini= (int) 1e9;
        while(l<=h){
            mid=l+(h-l)/2;
            mini=Math.min(mini,nums[mid]);
            // left half
            if(nums[mid]>nums[h]){
                l=mid+1;
                mini=Math.min(mini,nums[l]);
            }
            else{
                h=mid-1;
                mini=Math.min(mini,nums[l]);
            }
        }
        return mini;
    }
}