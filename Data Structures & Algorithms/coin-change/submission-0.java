class Solution {
    int[] coins;
    public int coinChange(int[] coins, int amount) {
        this.coins = coins;
        return calculate(coins.length-1,amount);
    }

    public int calculate(int n, int amount){
        if(amount == 0) return 0;
        if(amount < 0 || n < 0) return -1;

        int selected = calculate(n,amount-coins[n]);
        int notSelected = calculate(n-1,amount);
        if (selected < 0) return notSelected;
        if (notSelected < 0) return selected + 1;
        return Math.min(1 + selected, notSelected);

        //return 0;
    }
}
