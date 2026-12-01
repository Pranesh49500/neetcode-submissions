class Solution {
    public void sortColors(int[] nums) {
        int l=0,mid=0,h=nums.length-1;

        while(mid<=h){
            if(nums[mid]==0){
                swap(nums,l,mid);
                mid++;l++;
            }
            else if(nums[mid]==1)
                mid++;
            else{
                swap(nums,h,mid);
                h--;
            }
        }
    }

    private void swap(int[] nums,int a, int b){
        int temp= nums[a];
        nums[a]= nums[b];
        nums[b]= temp;
    }
}