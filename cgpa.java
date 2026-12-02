
class Restaurant {

    double tax = 0.10;

    double calculateTotalBill(double foodPrice) {
        return foodPrice + (foodPrice * tax);
    }

    int estimateDeliveryTime() {
        return 40;
    }
}

// Fast Food Restaurant
class FastFoodRestaurant extends Restaurant {

    double tax = 0.15;

    @Override
    double calculateTotalBill(double foodPrice) {
        return foodPrice + (foodPrice * tax);
    }

    @Override
    int estimateDeliveryTime() {
        return 20;
    }
}

// Fine Dining Restaurant
class FineDiningRestaurant extends Restaurant {

    @Override
    int estimateDeliveryTime() {
        return 60;
    }
}

// ================= MAIN CLASS =================

public class cgpa {

    public static void main(String[] args) {

        // ==================================
        // PROBLEM 08(b): FOOD ORDERING SYSTEM
        // ==================================

        System.out.println("===== FOOD ORDERING SYSTEM =====");

        Restaurant r1 = new Restaurant();
        Restaurant r2 = new FastFoodRestaurant();
        Restaurant r3 = new FineDiningRestaurant();

        double foodPrice = 1000;

        System.out.println("\nGeneral Restaurant");
        System.out.println("Total Bill: " +
                r1.calculateTotalBill(foodPrice));
        System.out.println("Delivery Time: " +
                r1.estimateDeliveryTime() + " minutes");

        System.out.println("\nFast Food Restaurant");
        System.out.println("Total Bill: " +
                r2.calculateTotalBill(foodPrice));
        System.out.println("Delivery Time: " +
                r2.estimateDeliveryTime() + " minutes");

        System.out.println("\nFine Dining Restaurant");
        System.out.println("Total Bill: " +
                r3.calculateTotalBill(foodPrice));
        System.out.println("Delivery Time: " +
                r3.estimateDeliveryTime() + " minutes");

        // ==================================
        // PROBLEM 08(c): CGPA CALCULATION
        // ==================================

        System.out.println("\n===== CGPA CALCULATION =====");

        // 5 Students and 5 Subjects
        double[][] gradePoints = {
                { 4.00, 3.75, 3.50, 4.00, 3.75 },
                { 3.50, 3.75, 4.00, 3.25, 3.50 },
                { 4.00, 4.00, 3.75, 3.50, 4.00 },
                { 3.25, 3.50, 3.75, 3.00, 3.50 },
                { 3.75, 4.00, 3.50, 3.75, 4.00 }
        };

        double[][] credits = {
                { 3, 3, 2, 3, 1 },
                { 3, 3, 2, 3, 1 },
                { 3, 3, 2, 3, 1 },
                { 3, 3, 2, 3, 1 },
                { 3, 3, 2, 3, 1 }
        };

        // Calculate CGPA
        for (int i = 0; i < 5; i++) {

            double totalPoints = 0;
            double totalCredits = 0;

            for (int j = 0; j < 5; j++) {

                totalPoints += gradePoints[i][j] * credits[i][j];

                totalCredits += credits[i][j];
            }

            double cgpa = totalPoints / totalCredits;

            System.out.printf(
                    "Student %d CGPA: %.2f%n",
                    i + 1, cgpa);
        }
    }
}
