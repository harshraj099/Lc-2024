class Solution {
    public int mySqrt(int x) {
       long l=0,h=x;
       while(l<=h){
        long mid=l+(h-l)/2;
        if((long)mid*mid<=x)l=mid+1;
        else h=mid-1;
       }
       return (int)h;
    }
}