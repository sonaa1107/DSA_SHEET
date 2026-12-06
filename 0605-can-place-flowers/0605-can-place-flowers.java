class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if(n==0)return true;
        int len=flowerbed.length;
        int left=0;
        while(left<len){
            if(flowerbed[left]==1)left=left+2;
            else{
                if((left==0 || flowerbed[left-1]==0) && (left==len-1 || flowerbed[left+1]==0)){
                    flowerbed[left]=1;
                    n--;
                    if(n==0)return true;
                }
                left++;
            }
        }
        return n==0;
    }
    
}