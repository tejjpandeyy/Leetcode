class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hp = new HashMap<>();

        int[] ans = new int[2];

        for (int i = 0; i < nums.length; i++) {
            hp.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];

            if ((hp.containsKey(diff) && hp.get(diff) != i)) {
                // ...
                ans[0]=i;
                ans[1]=hp.get(diff);
                return ans;

            }
        }
        return ans;

    }
}