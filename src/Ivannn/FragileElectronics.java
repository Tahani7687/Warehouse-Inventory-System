package Ivannn;

// A fragile electronics item.
public class FragileElectronics extends ElectronicsItem {

    private int fragileLevel;
    private double insuranceFee;

    // empty constructor
    public FragileElectronics() {
        this("", "", 0, 0.0, "", 0, 0, 0, 0.0);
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
     * @param fragileLevel the fragile level
     * @param insuranceFee the insurance fee
     */
    public FragileElectronics(String itemId, String name, int quantity, double unitPrice,
            String warehouseCode, int warrantyMonths, int voltage,
            int fragileLevel, double insuranceFee) {
        super(itemId, name, quantity, unitPrice, warehouseCode, warrantyMonths, voltage);
        setFragileLevel(fragileLevel);
        setInsuranceFee(insuranceFee);
    }

    public int getFragileLevel() {
        return fragileLevel;
    }

    public void setFragileLevel(int fragileLevel) {
        if (fragileLevel < 0) {
            throw new IllegalArgumentException("Fragile level cannot be negative");
        }
        this.fragileLevel = fragileLevel;
    }

    public double getInsuranceFee() {
        return insuranceFee;
    }

    public void setInsuranceFee(double insuranceFee) {
        if (insuranceFee < 0) {
            throw new IllegalArgumentException("Insurance fee cannot be negative");
        }
        this.insuranceFee = insuranceFee;
    }

    /**
     * Calculates the storage cost
     * @return the storage cost
     */
    @Override
    public double calculateStorageCost() {
        return super.calculateStorageCost() + getInsuranceFee();
    }

    /**
     * Packs the item for delivery
     * @return the packing message
     */
    public String packForDelivery() {
        return "Fragile item packed with extra protection.";
    }

    @Override
    public String toString() {
        return String.format("%s\nFragile Level: %d\nInsurance Fee: %.2f\nStorage Cost: %.2f",
                super.toString(), getFragileLevel(), getInsuranceFee(), calculateStorageCost());
    }
}
