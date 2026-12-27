class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        int n = prices.length;
        int m = discounts.length;
        Integer []priceidx = new Integer[n];
        for(int i=0;i<n;i++){
            priceidx[i]=i;
        }
            Arrays.sort(priceidx,(a,b)->prices[b]- prices[a]);
        
        Integer[] discidx = new Integer[m];
        for(int j=0;j<m;j++){
            discidx[j]=j;
        }
        
            Arrays.sort(discidx,(a,b)->discounts[b]- discounts[a]);
        
        double total =0;
        int k= Math.min(n,m);
        for(int i =0;i<k;i++){
            int p = prices[priceidx[i]];
            int q = discounts[discidx[i]];
            total = total + (p*(100.0-q))/100.0;
        }
        for(int i = k;i<n;i++){
            total = total + prices[priceidx[i]];
        }
        return total;
            
        
        
    }
}