class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        if(n==0){
            return 0;
        }
        int officer = 0;
        int res = 1;
        int CM = 1;
        while (CM<n){

            if (nums[CM]==nums[CM-1]){
                CM++;
                continue;
            }
            nums[officer+1] = nums[CM];
            officer++;
            res++;
            CM++;
        

        }
        return res;

    }
}