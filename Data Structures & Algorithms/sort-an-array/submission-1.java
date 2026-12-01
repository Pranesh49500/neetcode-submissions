class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }

    private void mergeSort(int[] nums,int l,int r){
        if(l>=r)
            return;
        
        int mid=(l+r)/2;

        mergeSort(nums,l,mid);
        mergeSort(nums,mid+1,r);
        merge(nums,l,mid,r);
    }

    private void merge(int[] nums,int l,int mid,int r){
        int n1=mid-l+1;
        int n2=r-mid;
        int[] left= new int[n1];
        int[] right= new int[n2];
        
        int k=0;
        for(int i=l;i<=mid;i++)
            left[k++]=nums[i];
        k=0;
        for(int i=mid+1;i<=r;i++)
            right[k++]=nums[i];

        int i=0,j=0;k=l;

        while(i<n1 && j<n2){
            if(left[i]<=right[j])
                nums[k++]=left[i++];
            else
                nums[k++]=right[j++];
        }

        while(i<n1)
            nums[k++]=left[i++];
        while(j<n2)
            nums[k++]=right[j++];
    }
}