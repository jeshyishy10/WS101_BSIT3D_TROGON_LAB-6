import java.util.ArrayList;
import java.util.Scanner;


record Product(String name, double price) {
}

public class ActSix {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Product Filter Program ===");


            ArrayList<Product> products = getProducts();


            System.out.println("\nAvailable Foods:");
            System.out.println("-------------------");
            for (Product product : products) {
                System.out.printf("- %s: Php%.2f%n", product.name(), product.price());
            }

            System.out.print("\nEnter minimum price to find expensive products: Php");
            double minPrice = scanner.nextDouble();


            long expensiveCount = products.stream()
                    .filter(product -> product.price() > minPrice)
                    .count();

            System.out.println("\n--- Results ---");
            System.out.printf("Number of products costing more than Php%.2f: %d%n", minPrice, expensiveCount);

            if (expensiveCount > 0) {
                System.out.println("\nExpensive products found:");
                System.out.println("-------------------------");
                products.stream()
                        .filter(product -> product.price() > minPrice)
                        .forEach(product ->
                                System.out.printf("- %s: Php%.2f%n", product.name(), product.price()));
            } else {
                System.out.printf("No products found above Php%.2f%n", minPrice);
            }
        } catch (Exception e) {
            System.out.println("Error: Invalid input. Please enter a valid number.");
        }
    }

    private static ArrayList<Product> getProducts() {
        ArrayList<Product> products = new ArrayList<>();

        // Add some products to the list
        products.add(new Product("Burger", 45.00));
        products.add(new Product("Fries", 30.00));
        products.add(new Product("Coke Float", 85.00));
        products.add(new Product("Spaghetti with Coke", 250.00));
        products.add(new Product("Carbonara with Coke", 250.00));
        products.add(new Product("Fried Chicken Bucket", 599.00));
        products.add(new Product("Spaghetti and Fried Chicken Bucket", 999.00));
        products.add(new Product("Frappe", 99.00));
        return products;
    }
}