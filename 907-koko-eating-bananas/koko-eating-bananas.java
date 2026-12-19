class Solution {
    public int minEatingSpeed(int[] piles, int h) {
            int l=0,hi=(int)1e9;
            while(l<=hi){
                int mid=l+(hi-l)/2;
                int time=0;
                for(int i=0;i<piles.length;i++){
                    time+=Math.ceil((double)piles[i]/mid);
                }

                if(time<=h)hi=mid-1;
                else l=mid+1;
            }
            return l;
    }
}