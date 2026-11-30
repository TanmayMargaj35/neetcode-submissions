
class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        int l = nums.length;
        for(int i = 0; i < l;i++)
        {
            if(seen.contains(nums[i]))
            {
                return true;
            }
            else
            {
                seen.add(nums[i]);
            }
        }
        return false;
    }
}