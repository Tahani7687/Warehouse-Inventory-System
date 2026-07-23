package Ivannn;

// A food item.
public class FoodItem extends InventoryItem {

    private String expiryDate;
    private boolean refrigerated;

    // empty constructor
    public FoodItem() {
        this("", "", 0, 0.0, "", "", false);
    }

    /**
     * Full constructor
     * @param itemId the item id
     * @param name the item name
     * @param quantity the quantity
     * @param unitPrice the unit price
     * @param warehouseCode the warehouse code
     * @param expiryDate the expiry date
     * @param refrigerated the refrigerated status
     */
    public FoodItem(String itemId, String name, int quantity, double unitPrice,
            String warehouseCode, String expiryDate, boolean refrigerated) {
        super(itemId, name, quantity, unitPrice, warehouseCode);
        setExpiryDate(expiryDate);
        setRefrigerated(refrigerated);
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate.trim();
    }

    public boolean isRefrigerated() {
        return refrigerated;
    }

    public void setRefrigerated(boolean refrigerated) {
        this.refrigerated = refrigerated;
    }

    /**
     * Calculates the storage cost
     * @return the storage cost
     */
    @Override
    public double calculateStorageCost() {
        return refrigerated ? getQuantity() * 3.0 : getQuantity() * 1.5;
    }

    // Returns the item category.
    @Override
    public String getItemCategory() {
        return "Food";
    }

    @Override
    public String toString() {
        return String.format("%s\nExpiry Date: %s\nRefrigerated: %b\nCategory: %s\nStorage Cost: %.2f",
                super.toString(), getExpiryDate(), isRefrigerated(), getItemCategory(), calculateStorageCost());
    }
}
