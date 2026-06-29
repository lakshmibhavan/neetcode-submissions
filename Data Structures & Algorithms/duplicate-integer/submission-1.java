class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> hm = new HashSet<>();
        boolean val=false;
        for(int i=0;i<nums.length;i++)
        {
          hm.add(nums[i]);
        }
        if(nums.length!=hm.size())
        {
            val = true;
        }
       
 return val;
    }
}
