public class FruitIntoBaskets {
    public int totalFruit(int[] fruits) {
        int lastFruit1 = -1, lastFruit2 = -1;
        int lastFruit1Count = 0;
        int max = 0, currentMax = 0;

        for (int fruit : fruits) {
            if (fruit == lastFruit1 || fruit == lastFruit2) {
                currentMax++;
            } else {
                // If it's a 3rd type, the new window starts from the last consecutive run of the previous fruit
                currentMax = lastFruit1Count + 1;
            }

            // Update tracking for the last seen fruits
            if (fruit == lastFruit1) {
                lastFruit1Count++;
            } else {
                lastFruit2 = lastFruit1;
                lastFruit1 = fruit;
                lastFruit1Count = 1;
            }

            max = Math.max(max, currentMax);
        }

        return max;
    }
}