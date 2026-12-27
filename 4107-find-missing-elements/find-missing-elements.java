class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        var res = new ArrayList<Integer>();
        Arrays.sort(nums);
        int i = nums[0];
        for(int ele:nums){
            while(ele>i){
                res.add(i);
                i++;
            }
            i++;
        }
        Collections.sort(res);
        return res;
    }
}