class Solution {
    public int trap(int[] height) {
        int size = height.length;
        int leftMaxArray[] = new int[size];
        leftMaxArray[0]=height[0];
        for(int i=1; i<size; i++){
            leftMaxArray[i]=Math.max(leftMaxArray[i-1],height[i]);
        }
        
        int rightMaxArray[] = new int[size];
        rightMaxArray[size-1]=height[size-1];
        for(int i=size-2; i>=0; i--){
            rightMaxArray[i]=Math.max(rightMaxArray[i+1],height[i]);
        }

        int waterTrapped = 0;
        for(int i=0; i<size; i++){
            int waterLevel = Math.min(rightMaxArray[i], leftMaxArray[i]);
            waterTrapped+= (waterLevel-height[i]);
        }
        return waterTrapped;
    }

}