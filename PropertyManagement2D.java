public class PropertyManagement2D {
    public static void main(String[] args) {
        // Define neighborhoods and property types
        String[] neighborhoods = {"Downtown", "Suburbs", "Waterfront", "Historic", "Beltline"};
        String[] propertyTypes = {"Apartment", "Townhouse", "Single Family", "Condo", "Mobile"};

        // Initialize 2D array with property prices (in thousands)
        double[][] propertyPrices = {
            {450.5, 625.8, 875.2, 525.3, 320.1},  // Downtown
            {325.2, 485.6, 725.9, 420.7, 275.4},  // Suburbs
            {895.7, 1125.4, 1850.6, 975.8, 650.3}, // Waterfront
            {550.8, 725.3, 950.1, 625.4, 380.9},  // Historic
            {485.3, 685.7, 825.9, 550.6, 325.8}   // Beltline
        };

        // Display the price matrix
        System.out.println("Property Price Matrix (in $000s):");
        displayPriceMatrix(propertyPrices);

        // Calculate and display average price by neighborhood
        System.out.println("\nAverage Price by Neighborhood:");
        for (int i = 0; i < neighborhoods.length; i++) {
            double sum = 0;
            for (int j = 0; j < propertyTypes.length; j++) {
                sum += propertyPrices[i][j];
            }
            double average = sum / propertyTypes.length;
            System.out.printf("%s: $%.2f%n", neighborhoods[i], average);
        }

        // Calculate and display average price by property type
        System.out.println("\nAverage Price by Property Type:");
        for (int j = 0; j < propertyTypes.length; j++) {
            double sum = 0;
            for (int i = 0; i < neighborhoods.length; i++) {
                sum += propertyPrices[i][j];
            }
            double average = sum / neighborhoods.length;
            System.out.printf("%s: $%.2f%n", propertyTypes[j], average);
        }

        // Find and display the least expensive price
double minPrice = propertyPrices[0][0];
        int minRow = 0, minCol = 0;

        for (int i = 0; i < propertyPrices.length; i++) {
            for (int j = 0; j < propertyPrices[i].length; j++) {
                if (propertyPrices[i][j] < minPrice) {
                    minPrice = propertyPrices[i][j];
                    minRow = i;
                    minCol = j;
                }
            }
        }

        System.out.printf("%nLeast Expensive Property:%n");
        System.out.printf("Location: %s, Type: %s, Price: $%.2f%n", 
                         neighborhoods[minRow], propertyTypes[minCol], minPrice);
    }

    // Method to display the price matrix
    public static void displayPriceMatrix(double[][] prices) {
        for (int i = 0; i < prices.length; i++) {
            for (int j = 0; j < prices[i].length; j++) {
                System.out.printf("%8.2f ", prices[i][j]);
            }
            System.out.println();
        }
    }
}