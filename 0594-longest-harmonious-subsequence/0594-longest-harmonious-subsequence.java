class Solution {
    public int findLHS(int[] nums) {
        
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i++){
            map.merge(nums[i] , 1 , Integer :: sum);
        }

        int maxLen = 0;

        for(int k : map.keySet()){
            if(map.containsKey(k+1)){
                maxLen = Math.max(maxLen , map.get(k) + map.get(k+1));
            }
        }
        return maxLen;
    }
}