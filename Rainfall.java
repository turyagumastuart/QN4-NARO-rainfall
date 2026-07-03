import java.util.Random;

public class Rainfall {
    public static void main(String[] args) {
        final int DAYS_IN_MONTH = 30;
        final int MAX_RAINFALL = 60;   // maximum random mm
        int[] rainfall = new int[DAYS_IN_MONTH];

        Random random = new Random();

        // (i) Generate 30 random daily rainfall readings between 0 and 60 mm
        for (int day = 0; day < DAYS_IN_MONTH; day++) {
            rainfall[day] = random.nextInt(MAX_RAINFALL + 1); // 0 to 60 inclusive
        }

        // (ii) Compute total and average monthly rainfall
        int totalRainfall = 0;
        for (int day = 0; day < DAYS_IN_MONTH; day++) {
            totalRainfall += rainfall[day];
        }

        double averageRainfall = (double) totalRainfall / DAYS_IN_MONTH;

        // (iii) Count number of wet days (rainfall > 30 mm)
        int wetDays = 0;
        for (int day = 0; day < DAYS_IN_MONTH; day++) {
            if (rainfall[day] > 30) {
                wetDays++;
            }
        }

        // Display daily readings (optional but useful)
        System.out.println("Daily rainfall readings (mm):");
        for (int day = 0; day < DAYS_IN_MONTH; day++) {
            System.out.println("Day " + (day + 1) + ": " + rainfall[day] + " mm");
        }

        // Display total, average, and wet days
        System.out.println();
        System.out.println("Total monthly rainfall: " + totalRainfall + " mm");
        System.out.println("Average daily rainfall: " + averageRainfall + " mm");
        System.out.println("Number of wet days (rainfall > 30 mm): " + wetDays);

        // (iv) Classify the month using if-else-if
        if (totalRainfall <= 300) {
            System.out.println("Month classification: Dry");
        } else if (totalRainfall < 600) { // 301–599
            System.out.println("Month classification: Normal");
        } else { // totalRainfall >= 600
            System.out.println("Month classification: Flood-risk");
        }
    }
}