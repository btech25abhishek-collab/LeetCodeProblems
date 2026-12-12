class Solution {
    public int missingNumber(int[] nums) {
       Arrays.sort(nums);
       int arrsum=0; int nsum=0;
       for( int i=0;i<=nums.length;i++){
        nsum+=i;
       }
       for(int i=0;i<nums.length;i++){
           arrsum+=nums[i];
    

       } return nsum-arrsum;
    }
}