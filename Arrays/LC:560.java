class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> prefixsum = new HashMap<>();
        int c=0,cs=0;
        prefixsum.put(0,1);
        for(int num : nums){
            cs+=num;
            if(prefixsum.containsKey(cs-k)){
                c+=prefixsum.get(cs-k);
            }
            prefixsum.put(cs,prefixsum.getOrDefault(cs,0)+1);
        }
        return c;
    }
}
