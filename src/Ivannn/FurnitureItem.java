package Ivannn;

// A furniture item.
public class FurnitureItem extends InventoryItem {

    private String material;
    private boolean assembled;

    // empty constructor
    public FurnitureItem() {
        this("", "", 0, 0.0, "", "", false);
    }

    /**
     * Full constructor
     * @param itemId the item id
     * @param name the item name
     * @param quantity the quantity
     * @param unitPrice the unit price
     * @param warehouseCode the warehouse code
     * @param material the material
     * @param assembled the assembled status
     */
    public FurnitureItem(String itemId, String name, int quantity, double unitPrice,
            String warehouseCode, String material, boolean assembled) {
        super(itemId, name, quantity, unitPrice, warehouseCode);
        setMaterial(material);
        setAssembled(assembled);
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material.trim();
    }

    public boolean isAssembled() {
        return assembled;
    }

    public void setAssembled(boolean assembled) {
        this.assembled = assembled;
    }

    /**
     * Calculates the storage cost
     * @return the storage cost
     */
    @Override
    public double calculateStorageCost() {
        return assembled ? getQuantity() * 4.0 : getQuantity() * 2.8;
    }

    // Returns the item category.
    @Override
    public String getItemCategory() {
        return "Furniture";
    }

    @Override
    public String toString() {
        return String.format("%s\nMaterial: %s\nAssembled: %b\nCategory: %s\nStorage Cost: %.2f",
                super.toString(), getMaterial(), isAssembled(), getItemCategory(), calculateStorageCost());
    }
}
