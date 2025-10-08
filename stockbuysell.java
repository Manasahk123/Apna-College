import java.util.*;
public class stockbuysell {
    public static int stock(int[] prices){
int maxProfit =0;
int buyPrice = Integer.MAX_VALUE;

for(int i=0;i<prices.length;i++){
    if(buyPrice<prices[i]){
        maxProfit=prices[i]-buyPrice;
    }else{
        buyPrice=prices[i];
    }
}
return maxProfit;
    }
        public static void main(String args[]){
            int prices[]={1,5,4,6,7};
            System.out.print(stock(prices));
    }
}
