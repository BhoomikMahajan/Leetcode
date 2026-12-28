class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> arr = new ArrayList<>();

        if(n == 0) return arr;

        Arrays.sort(nums);

        int freq = 1, ans = nums[0];

        for(int i = 1; i < n; i++) {
            if(nums[i] == nums[i-1]) {
                freq++;
            }
            else {
                if(freq > n/3) {
                    arr.add(ans);
                }

                freq = 1;
                ans = nums[i];
            }
        }

        // Check last group
        if(freq > n/3) {
            arr.add(ans);
        }

        return arr;
    }
}