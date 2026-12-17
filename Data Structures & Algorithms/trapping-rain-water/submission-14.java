class Solution {
    public int trap(int[] height) {
        int max = 0;
        int l =0, r= height.length-1;
        int lMax=height[l],rMax=height[r];
        while(l<r){
            if(lMax<rMax){
                l++;
                lMax = Math.max(lMax,height[l]);
                max+=lMax-height[l];
            }else{
                r--;
                rMax = Math.max(rMax,height[r]);
                max+=rMax-height[r];
            }
        }
        return max;
    }
}
