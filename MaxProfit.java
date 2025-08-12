public class MaxProfit {
    static int maxProfit(int[] prices){
        int min=0;
        int max=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]<prices[i-1]){
                min=prices[i];
            }
        }
        return min;

            
        for(int i=1;i<prices.length;i++){
            if(prices[i]>prices[i-1]){
                    max=prices[i];
            }
            
        }
        return max;
        return max-min;
    }
    public static void main(String[] args) {
        int[]prices = {7,1,5,3,6,4};
        int ans=maxProfit(prices);
        System.out.println(ans);

    }
}
