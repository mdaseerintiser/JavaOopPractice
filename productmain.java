class ProductFilter {

    // By category
    void filterProducts(String category) {
        System.out.println("Searching by category: " + category);
    }

    // By price range
    void filterProducts(double minPrice, double maxPrice) {
        System.out.println("Searching by price: $" + minPrice + " - $" + maxPrice);
    }

    // By brand
    void filterProducts(String brand, int brandSearch) {
        System.out.println("Searching by brand: " + brand);
    }

    // By category and price range
    void filterProducts(String category, double minPrice, double maxPrice) {
        System.out.println("Searching " + category +
                " products between $" + minPrice + " and $" + maxPrice);
    }

    // By category, price range and brand
    void filterProducts(String category, double minPrice,
                        double maxPrice, String brand) {
        System.out.println("Searching " + brand + " " + category +
                " products between $" + minPrice + " and $" + maxPrice);
    }
}

public class productmain {
    public static void main(String[] args) {

        ProductFilter p = new ProductFilter();

        p.filterProducts("electronics");

        p.filterProducts(100, 500);

        p.filterProducts("Apple", 1);

        p.filterProducts("electronics", 100, 500);

        p.filterProducts("electronics", 100, 500, "Apple");
    }
}


/*

import java.util.Scanner;

class ProductFilter {

    // By category
    void filterProducts(String category) {
        System.out.println("Searching by category: " + category);
    }

    // By price range
    void filterProducts(double minPrice, double maxPrice) {
        System.out.println("Searching by price: $" + minPrice + " - $" + maxPrice);
    }

    // By brand
    void filterProducts(String brand, int brandSearch) {
        System.out.println("Searching by brand: " + brand);
    }

    // By category and price range
    void filterProducts(String category, double minPrice, double maxPrice) {
        System.out.println("Searching " + category +
                " products between $" + minPrice + " and $" + maxPrice);
    }

    // By category, price range and brand
    void filterProducts(String category, double minPrice,
                        double maxPrice, String brand) {
        System.out.println("Searching " + brand + " " + category +
                " products between $" + minPrice + " and $" + maxPrice);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ProductFilter p = new ProductFilter();

        System.out.print("Enter category: ");
        String category = input.nextLine();

        System.out.print("Enter minimum price: ");
        double min = input.nextDouble();

        System.out.print("Enter maximum price: ");
        double max = input.nextDouble();

        input.nextLine(); // consume newline

        System.out.print("Enter brand: ");
        String brand = input.nextLine();

        p.filterProducts(category);
        p.filterProducts(min, max);
        p.filterProducts(brand, 1);
        p.filterProducts(category, min, max);
        p.filterProducts(category, min, max, brand);

        input.close();
    }
}



*/