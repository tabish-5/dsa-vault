public class MaximumPointsYouCanObtainfromCards  {

    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length, sum = 0;
        if (n == k) {
            for (int i : cardPoints) {
                sum += i;
            }
            return sum;
        }

        for (int i = 0; i < k; i++) {
            sum += cardPoints[i];
        }

        int max = sum;

        for (int i = 0; i < k; i++) {
            sum = sum - cardPoints[k-1-i] + cardPoints[n-1-i];
            max = Math.max(max, sum);
        }

        return max;
    }
}