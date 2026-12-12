class Solution {
    public long maxProduct(int[] nums) {
        int n= nums.length;
        Arrays.sort(nums);
        long a=nums[n-1],c= nums[n-3],b=nums[n-2];
        long x=nums[0],y=nums[1];
        long max=100000,min=-100000;
        long case1 =Math.max((long)max*b*a,(long)max*x*y);
        long case2= (long)min*x*a;
        return Math.max(case1,case2);
    }
}