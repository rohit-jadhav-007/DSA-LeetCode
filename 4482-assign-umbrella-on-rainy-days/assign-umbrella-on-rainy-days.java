class Solution {
    public String[] assignUmbrella(int[] rain) {
        String nums[] = new String[rain.length];
        int a = 0;
        int b = 0;
        for(int i =0;i<rain.length-1;i++){
            if(rain[i] == rain[i + 1] && rain[i] == 1 && rain[i+1] == 1){
                if (a <= b) {
                    nums[i] = "Alice";
                    a++;
                } else {
                    nums[i] = "Bob";
                    b++;
                }
            } else if(rain[i] == 0){
                nums[i] = "None";
            } else if(rain[i] != rain[i + 1] && rain[i] == 1 && rain[i+1] != 1){
                nums[i] = "Bob";
                b++;
            }
        }
        if(rain[rain.length-1] == 1){
            nums[rain.length-1] = "Bob";
        } else {
            nums[rain.length-1] = "None";
        }
        return nums;
    }
}