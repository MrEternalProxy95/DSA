class Solution {
    public int minElement(int[] nums) {
        int[] SA = new int[nums.length];
        int i=0;
        for(int ele:nums){
            SA[i]=sumdigits(ele);
            i++;
        }
        Arrays.sort(SA);
        return SA[0];
    }
    public static int sumdigits(int a){
        int sum =0;
        while(a!=0){
            int digit = a%10;
            sum+=digit;
            a=a/10;
        }
        return sum;
    }
}