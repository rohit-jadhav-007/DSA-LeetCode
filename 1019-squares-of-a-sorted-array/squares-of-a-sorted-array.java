class Solution{
    public static void main(String args[]){
        int arr[] = {-4,-1,0,3,10};
        System.out.print("Unsorted Array Square - ");
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        
        int ret[] = sortedSquares(arr);
        System.out.print("Sorted Array Square - ");
        for(int i = 0;i<ret.length;i++){
            System.out.print(ret[i] + " ");
        }
    }

    public static int[] sortedSquares(int nums[]){
        int [] res = new int[nums.length];
        int i = 0;
        int j = nums.length-1;
        int k = nums.length-1;

        while(i<=j){
            if(nums[i]*nums[i]>nums[j]*nums[j]){
                res[k] = nums[i]*nums[i];
                k--;
                i++;
            }else{
                res[k] = nums[j]*nums[j];
                j--;
                k--;
            }    
        }
        return res;
    }
}