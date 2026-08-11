class Solution {
    public int missingNumber(int[] nums) {
        int i;
        HashMap<Integer,Integer>hp=new HashMap<>();
         for( i=0;i<nums.length;i++){
            hp.put(nums[i],hp.getOrDefault(nums[i],0)+1);
         }

        for( i=0;i<nums.length;i++)
        {
            if(!hp.containsKey(i))
            {
                return i;
            }
        }
        return i;
        
    }
}