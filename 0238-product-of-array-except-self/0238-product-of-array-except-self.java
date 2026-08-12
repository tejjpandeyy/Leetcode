class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];
        int[] answer = new int[nums.length];

        int pro = 1;

       
        for (int i = 0; i < nums.length; i++) {
            prefix[i] = pro;
            pro = pro * nums[i];
        }

        pro = 1;

      
        for (int i = nums.length - 1; i >= 0; i--) {
            suffix[i] = pro;
            pro = pro * nums[i];
        }

      
        for (int i = 0; i < nums.length; i++) {
            answer[i] = prefix[i] * suffix[i];
        }

        return answer;
    }
}