class Solution {
      
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer,Integer>hp=new HashMap<>();
        for (int i=0;i<nums.length;i++)
        {
        hp.put(nums[i], hp.getOrDefault(nums[i], 0) + 1);
        }
        for(int values:hp.values())
        {
            if(values>1)

            {
                return true;
            }
            
        }
        return false;
       
        
    }
}