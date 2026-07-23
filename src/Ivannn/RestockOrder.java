package Ivannn;

// Restock order details.
public class RestockOrder {

    private final int ORDER_NUMBER;
    private String orderId;
    private String orderDate;
    private int itemCount;
    private double totalCost;
    private Supplier supplier;
    private static int count;

    // empty constructor
    public RestockOrder() {
        this("", "", 0, 0.0, null);
    }

    /**
     * Full constructor
     * @param orderId the order id
     * @param orderDate the order date
     * @param itemCount the item count
     * @param totalCost the total cost
     * @param supplier the supplier
     */
    public RestockOrder(String orderId, String orderDate, int itemCount, double totalCost, Supplier supplier) {
        this.ORDER_NUMBER = generateId();
        setOrderId(orderId);
        setOrderDate(orderDate);
        setItemCount(itemCount);
        setTotalCost(totalCost);
        setSupplier(supplier);
        count++;
    }

    public int getOrderNumber() {
        return ORDER_NUMBER;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId.trim();
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate.trim();
    }

    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        if (itemCount < 0) {
            throw new IllegalArgumentException("Item count cannot be negative");
        }
        this.itemCount = itemCount;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        if (totalCost < 0) {
            throw new IllegalArgumentException("Total cost cannot be negative");
        }
        this.totalCost = totalCost;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        RestockOrder.count = count;
    }

    private int generateId() {
        int min = 1000;
        int max = 9999;
        return (int)(Math.random() * (max - min + 1)) + min;
    }

    /**
     * Calculates the order total
     * @return the order total
     */
    public double calculateOrderTotal() {
        return getTotalCost();
    }

    public boolean isInStock() {
        return itemCount > 0;
    }

    @Override
    public String toString() {
        return String.format("Order Number: %d\nOrder ID: %s\nOrder Date: %s\nItem Count: %d\nTotal Cost: %.2f\nSupplier:\n%s",
                getOrderNumber(), getOrderId(), getOrderDate(), getItemCount(), calculateOrderTotal(), getSupplier());
    }
}
