package Ivannn;

// An electronics item.
public class ElectronicsItem extends InventoryItem {

    private int warrantyMonths;
    private int voltage;

    // empty constructor
    public ElectronicsItem() {
        this("", "", 0, 0.0, "", 0, 0);
    }

    /**
     * Full constructor
     * @param itemId the item id
     * @param name the item name
     * @param quantity the quantity
     * @param unitPrice the unit price
     * @param warehouseCode the warehouse code
     * @param warrantyMonths the warranty months
     * @param voltage the voltage
     */
    public ElectronicsItem(String itemId, String name, int quantity, double unitPrice,
            String warehouseCode, int warrantyMonths, int voltage) {
        super(itemId, name, quantity, unitPrice, warehouseCode);
        setWarrantyMonths(warrantyMonths);
        setVoltage(voltage);
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        if (warrantyMonths < 0) {
            throw new IllegalArgumentException("Warranty months cannot be negative");
        }
        this.warrantyMonths = warrantyMonths;
    }

    public int getVoltage() {
        return voltage;
    }

    public void setVoltage(int voltage) {
        if (voltage < 0) {
            throw new IllegalArgumentException("Voltage cannot be negative");
        }
        this.voltage = voltage;
    }

    /**
     * Calculates the storage cost
     * @return the storage cost
     */
    @Override
    public double calculateStorageCost() {
        return getQuantity() * 2.5;
    }

    // Returns the item category.
    @Override
    public String getItemCategory() {
        return "Electronics";
    }

    @Override
    public String toString() {
        return String.format("%s\nWarranty Months: %d\nVoltage: %d\nCategory: %s\nStorage Cost: %.2f",
                super.toString(), getWarrantyMonths(), getVoltage(), getItemCategory(), calculateStorageCost());
    }
}
