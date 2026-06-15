import java.util.*;

public class ProductModule {

    static List<String> products = new ArrayList<>();

    public static void addProduct(String name) {
        products.add(name);
        System.out.println("Added: " + name);
    }

    public static void viewProducts() {
        System.out.println(products);
    }

    public static void deleteProduct(String name) {
        products.remove(name);
        System.out.println("Deleted: " + name);
    }
}