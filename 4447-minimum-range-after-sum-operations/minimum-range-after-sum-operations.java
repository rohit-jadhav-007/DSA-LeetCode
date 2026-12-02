class Solution {
    public int minRange(int a, int b, int c) {
        if(a > b+c){
            a = b+c;
        }
        if(b > a+c){
            b = a+c;
        }
        if(c > a+b){
            c = a+b;
        }

        return Math.max(a,Math.max(b,c)) - Math.min(a,Math.min(b,c));
    }
}