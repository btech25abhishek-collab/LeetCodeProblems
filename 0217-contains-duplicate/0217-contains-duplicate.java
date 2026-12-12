class Solution {
    public boolean containsDuplicate(int[] nums) {
        boolean duplicate =false;
        int i=0; int j=nums.length-1;
        while(i<nums.length){
        while(j>=0){
            if(nums[i]==nums[j]){
                duplicate=true; 
            }
            j--;
            }    
            i++;
        }return duplicate;
    }
}