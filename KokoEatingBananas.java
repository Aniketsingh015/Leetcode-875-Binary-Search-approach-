import java.util.Arrays;

public class KokoEatingBananas {

    // Function to calculate total hours needed at speed = mid
    public static long totalhour(int[] piles, int mid){
        long totalhrs = 0;

        for(int i = 0; i < piles.length; i++){
            totalhrs += (long)Math.ceil((double)piles[i] / mid);
        }

        return totalhrs;
    }

    // Binary search function
    public static int minEatingSpeed(int[] piles, int h) {

        int max = Arrays.stream(piles).max().getAsInt();

        int low = 1;
        int high = max;
        int ans = max;

        while(low <= high){
            int mid = low + (high - low) / 2;   // safer than (low+high)/2

            long totalh = totalhour(piles, mid);

            if(totalh <= h){
                ans = mid;
                high = mid - 1;   // try smaller speed
            } else {
                low = mid + 1;    // increase speed
            }
        }

        return ans;
    }

    // MAIN METHOD FOR TESTING
    public static void main(String[] args) {

        // Test Case 1
        int[] piles1 = {3, 6, 7, 11};
        int h1 = 8;
        System.out.println("Test Case 1:");
        System.out.println("Minimum Eating Speed = " + minEatingSpeed(piles1, h1));
        System.out.println("Expected Output = 4\n");

        // Test Case 2
        int[] piles2 = {30, 11, 23, 4, 20};
        int h2 = 5;
        System.out.println("Test Case 2:");
        System.out.println("Minimum Eating Speed = " + minEatingSpeed(piles2, h2));
        System.out.println("Expected Output = 30\n");

        // Test Case 3
        int[] piles3 = {30, 11, 23, 4, 20};
        int h3 = 6;
        System.out.println("Test Case 3:");
        System.out.println("Minimum Eating Speed = " + minEatingSpeed(piles3, h3));
        System.out.println("Expected Output = 23\n");

        // Test Case 4 (Large values)
        int[] piles4 = {1000000000};
        int h4 = 2;
        System.out.println("Test Case 4:");
        System.out.println("Minimum Eating Speed = " + minEatingSpeed(piles4, h4));
        System.out.println("Expected Output = 500000000\n");
    }
}