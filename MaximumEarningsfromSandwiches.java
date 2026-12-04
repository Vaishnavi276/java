public class MaximumEarningsfromSandwiches {
    public static long maxEarnings(int B, int F, int X, int Y) {
        long maxProfit = 0;
        int maxPlain = Math.min(B / 2, F);
        for (int p = 0; p <= maxPlain; p++) {
            int remainingBread = B - (2 * p);
            int remainingFilling = F - p;
            int club = Math.min(
                remainingBread / 3,
                remainingFilling / 2
            );
            long earnings = (long) p * X + (long) club * Y;
            if (earnings > maxProfit) {
                maxProfit = earnings;
            }
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        int B = 6;
        int F = 4;
        int X = 3;
        int Y = 5;
        System.out.println(maxEarnings(B, F, X, Y));
    }  
}