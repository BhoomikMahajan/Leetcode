// using sorting
class Solution {
    public int majorityElement(int[] nums) {
        int n =nums.length-1;

        //sort
        Arrays.sort(nums);
        int freq =1 ; int ans = nums[0];
        for(int i =1 ; i<n ; i++){
            if(nums[i]==nums[i-1]){
                freq++;
            }
            else if (freq > n/2){
                return ans ;
            }
            else{
                freq =1 ;
                ans= nums[i];
            }
            

        }
         return ans;
    }
}