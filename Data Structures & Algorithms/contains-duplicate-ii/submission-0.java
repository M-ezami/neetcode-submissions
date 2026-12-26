class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
      HashMap<Integer,Integer> urmama = new HashMap<>();
        for(int i = 0; i< nums.length; i++){
                if (urmama.containsKey(nums[i])){
                    int checkValue = urmama.get(nums[i]);
                    if(i-checkValue <= k ){
                        return true;
                    }
                }
            urmama.put(nums[i],i);
        }  
        return false;
    }
}