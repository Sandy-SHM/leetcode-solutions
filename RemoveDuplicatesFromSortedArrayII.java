class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int officer = 1;
        int res = 2; 
        int CM = 2;
        if (n== 0) {
            return 0;
        }
        if (n <= 2) {
            return n;
        }
        while (CM<n) {
            if (nums[CM]== nums[res-2]){
                CM++;
                continue;

            }
            nums[officer+1] = nums[CM];
            res++;
            CM++;
            officer++;
            
        }
        return res;
    }
    
}