import java.util.*;

public class stockSpan{

    public static void stockspan(int stocks[],int span[]){
        Stack<Integer> s = new Stack<>();
        span[0] = 1;

        for(int i=1;i<span.length;i++){
            int currPrice =stocks[i];
            //remove smaller elements index from the stock to find prevHigh
            while(!s.isEmpty() && currPrice > stocks[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                span[i] = i+1;
            }else{
                span[i] = i - s.peek();
            }
            s.push(i);
        }
    }
    public static void main(String args[]){
        int stocks[] = {100,80,60,70,85,100};
        int span[] = new int[stocks.length];

        stockspan(stocks,span);

        for(int i=0;i<span.length;i++){
            System.out.print(span[i]+" ");
        }
    }
}