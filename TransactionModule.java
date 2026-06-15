import java.util.*;

public class TransactionModule {

    static List<String> transactions = new ArrayList<>();

    public static void addTransaction(String t) {
        transactions.add(t);
        System.out.println("Added: " + t);
    }

    public static void viewTransactions() {
        System.out.println(transactions);
    }
}import java.util.*;

public class TransactionModule {

    static List<String> transactions = new ArrayList<>();

    public static void addTransaction(String t) {
        transactions.add(t);
        System.out.println("Added: " + t);
    }

    public static void viewTransactions() {
        System.out.println(transactions);
    }
}