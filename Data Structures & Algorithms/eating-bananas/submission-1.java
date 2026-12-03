class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l=1,mid=0;
        int r= Arrays.stream(piles).max().getAsInt();

        while(l<r){
            mid=l+(r-l)/2;
            if(check(piles,h,mid))
                r=mid;
            else
                l=mid+1;
        }
        return l;
    }

    private boolean check(int[] piles,int h,int k){
        int sum=0;
        for(int i:piles)
            sum+=Math.ceil((double)i/k);
        
        if(sum<=h)
            return true;
        return false;
    }
}





//[3,6,7,11] h=8