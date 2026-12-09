class Solution {
    public int minimumDeletions(int[] nums) {
        int maxIndex = 0;
        int minIndex = 0;
        for(int i = 1;i<nums.length;i++){
            if(nums[i] > nums[maxIndex]){
                maxIndex = i;
            }
            if(nums[i] < nums[minIndex]){
                minIndex = i;
            }
        }
        int left = Math.min(maxIndex, minIndex);
        int right = Math.max(maxIndex, minIndex);

        int removeFromFront = right+1;
        int removeFromBack = nums.length - left;

        int removeFromBothSide = (left + 1) + (nums.length-right);

        return Math.min(removeFromFront, Math.min(removeFromBack, removeFromBothSide));
    }
}