package Ivannn;

// Stock operations for warehouse classes.
public interface StockOperations {

    int MIN_STOCK = 1;

    void restock(int amount);

    void issueStock(int amount);

    boolean isInStock();
}
