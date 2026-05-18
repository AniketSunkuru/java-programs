import java.util.*;

public class TrappingRainWater {
    public static int trappedRainwater(int height[]){
        int n=height.length;
        //calculate left max boundary
        int leftMaxBoundary[]=new int[n];
        leftMaxBoundary[0]=height[0];
        for(int i=1;i<n;i++){
            leftMaxBoundary[i]=Math.max(height[i], leftMaxBoundary[i-1]);
        }

        //calculate right max boundary
        int rightMaxBoundary[]=new int[n];
        rightMaxBoundary[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--){
            rightMaxBoundary[i]=Math.max(height[i], rightMaxBoundary[i+1]);
        }

        int trappedWater=0;
        //calculate waterlevel
        for(int i=0;i<n;i++){
            int waterLevel=Math.min(leftMaxBoundary[i], rightMaxBoundary[i]);
            //calculate TrappedWater

            trappedWater=trappedWater+waterLevel-height[i];
        }
       
        return trappedWater;
    }
    public static void main(String[] args) {
        int arr[]={4,2,0,6,3,2,5};
        System.out.println("Total Trapped Water is : "+trappedRainwater(arr));;
    }
}
