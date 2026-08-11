class Solution {
    
    public int singleNumber(int[] nums) {
       
        HashMap<Integer,Integer> hp=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            hp.put(nums[i],hp.getOrDefault(nums[i],0)+1);

        }
        for(int values:hp.keySet())
        {
            if(hp.get(values)==1)
            {
                return values;
            }

        }
        return -1;
        
       
    }
   
}