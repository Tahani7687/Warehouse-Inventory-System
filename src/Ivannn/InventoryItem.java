package Ivannn;

// Abstract inventory item.
public abstract class InventoryItem implements StockOperations {

    private final String itemId;
    private String name;
    private int quantity;
    private double unitPrice;
    private String warehouseCode;
    private static int totalItems;

    // empty constructor
    public InventoryItem() {
        this("", "", 0, 0.0, "");
    }

    /**
     * Full constructor
     * @param itemId the item id
     * @param name the item name
     * @param quantity the quantity
     * @param unitPrice the unit price
     * @param warehouseCode the warehouse code
     */
    public InventoryItem(String itemId, String name, int quantity, double unitPrice, String warehouseCode) {
        this.itemId = itemId;
        setName(name);
        setQuantity(quantity);
        setUnitPrice(unitPrice);
        setWarehouseCode(warehouseCode);
        totalItems++;
    }

    public String getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name.trim();
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative");
        }
        this.unitPrice = unitPrice;
    }

    public String getWarehouseCode() {
        return warehouseCode;
    }

    public void setWarehouseCode(String warehouseCode) {
        this.warehouseCode = warehouseCode.trim();
    }

    public static int getTotalItems() {
        return totalItems;
    }

    public static void setTotalItems(int totalItems) {
        InventoryItem.totalItems = totalItems;
    }

    @Override
    public void restock(int amount) {
        if (amount < MIN_STOCK) {
            throw new IllegalArgumentException("Amount must be at least 1");
        }
        quantity += amount;
    }

    @Override
    public void issueStock(int amount) {
        if (amount < MIN_STOCK) {
            throw new IllegalArgumentException("Amount must be at least 1");
        }
        if (amount > quantity) {
            throw new IllegalArgumentException("Amount cannot exceed quantity");
        }
        quantity -= amount;
    }

    @Override
    public boolean isInStock() {
        return quantity > 0;
    }

    /**
     * Calculates the storage cost
     * @return the storage cost
     */
    public abstract double calculateStorageCost();

    // Returns the item category.
    public abstract String getItemCategory();

    @Override
    public String toString() {
        return String.format("Item ID: %s\nName: %s\nQuantity: %d\nUnit Price: %.2f\nWarehouse Code: %s",
                getItemId(), getName(), getQuantity(), getUnitPrice(), getWarehouseCode());
    }
}
