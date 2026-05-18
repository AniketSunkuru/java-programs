import java.util.*;

public class maxAreaHistogram{
    public static void maxArea(int height[]){

        int maxArea =0 ;
        //next smallest right
        int nsr[] = new int[height.length]; 
        int nsl[] = new int[height.length];

        Stack<Integer> s = new Stack<>();
        int n = height.length;
        //next smallest right(we are storing the index not value)
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() && height[i] <= height[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i] = n;
            }else{
                nsr[i] = s.peek();
            }
            s.push(i);
        }

        //next smallest left
        s = new Stack<>();//empty the stack

        for(int i=0;i<n;i++){
            while(!s.isEmpty() && height[i] <= height[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i] = -1;
            }else{
                nsl[i] = s.peek();
            }
            s.push(i);
        }

        //area = height*width  , width = l-r-1 (nsr-nsl-1)
        for(int i=0;i<n;i++){
            int width = nsr[i] - nsl[i] -1;
            int area = height[i] * width;
            maxArea = Math.max(area,maxArea);
        }
        System.out.println("the maximum rectangular area is:"+maxArea);
    }
    public static void main(String args[]){
        int height[] = {2,1,5,6,2,3};
        maxArea(height);
    }
}