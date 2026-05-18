import java.util.*;

public class BuyAndSellStocks {

    public static int buyAndSell(int prices[]){
        //Buying price should be minimum for max Profit
        int buyPrice=Integer.MAX_VALUE;//infinity
        int maxProfit=0;

        for(int i=0;i<prices.length;i++){
            //if buying price is less thsn seling price
            if(buyPrice<prices[i]){
                //profit=selling price - buying price
                int profit = prices[i]-buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            }
            else{
                //if seling price is less than  buying price the buy again at current price
                buyPrice=prices[i];
            }
        }
        return maxProfit;

    }
    public static void main(String[] args) {
        int prices[]={7,1,5,3,6,4};
        System.out.print("THe MAximum Profit Is :"+buyAndSell(prices));
    }
}
