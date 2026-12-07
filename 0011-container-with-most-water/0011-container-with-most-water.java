class Solution {
    public int maxArea(int[] height) {
        int i=0;
        int j=height.length-1;
        int ans=0;
              int max=0;
        while(i<j){
            int M=Math.min(height[i],height[j]);
            ans=M*(j-i);
            if(ans>max){
                max=ans;
            }
            if(height[i]<height[j]){
                i++;
            } 
            else{
                j--;
            }
        }
        return max;
    }
}