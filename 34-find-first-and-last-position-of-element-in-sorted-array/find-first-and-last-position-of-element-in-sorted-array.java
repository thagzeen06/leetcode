class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n=nums.length;
        int left=0;
        int r=n-1;
        int first=-1;
        int last=-1;
        while(left<=r){
            int mid=left+(r-left)/2;
            if(nums[mid]<target){
                 left=mid+1;
            }else if(target==nums[mid]){
              first=mid;
               r =mid-1;
            }
            else{
                r=mid-1;
            }
        }
         left=0;
         r=n-1;
          while(left<=r){
            int mid=left+(r-left)/2;
            if(nums[mid]<target){
                 left=mid+1;
            }else if(target==nums[mid]){
            last=mid;
              left=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return new int[]{first,last};
    }
}