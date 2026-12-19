class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int l=1,h=(int)1e9;

        while(l<=h){
            int mid=l+(h-l)/2;
            int sum=0;
            for(int i=0;i<nums.length;i++){
                sum+=Math.ceil((double)nums[i]/mid);
            }
            if(sum<=threshold)h=mid-1;
            else l=mid+1;
        }
        return l;
    }
}