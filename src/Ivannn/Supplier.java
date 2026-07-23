package Ivannn;

// Supplier details.
public class Supplier {

    private String supplierId;
    private final String supplierRef;
    private String name;
    private String phone;
    private String city;
    private static int supplierCount;

    // empty constructor
    public Supplier() {
        this("", "", "", "");
    }

    /**
     * Full constructor
     * @param supplierId the supplier id
     * @param name the supplier name
     * @param phone the phone number
     * @param city the city
     */
    public Supplier(String supplierId, String name, String phone, String city) {
        setSupplierId(supplierId);
        setName(name);
        setPhone(phone);
        setCity(city);
        this.supplierRef = generateSupplierRef();
        supplierCount++;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId.trim();
    }

    public String getSupplierRef() {
        return supplierRef;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone.trim();
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city.trim();
    }

    public static int getSupplierCount() {
        return supplierCount;
    }

    public static void setSupplierCount(int supplierCount) {
        Supplier.supplierCount = supplierCount;
    }

    /**
     * @return Lab 1.2 style derived reference
     */
    private String generateSupplierRef() {
        String namePart = "";
        if (name != null && name.length() >= 2) {
            namePart = name.substring(0, 2);
        }
        String idPart = "";
        if (supplierId != null && supplierId.length() >= 2) {
            idPart = supplierId.substring(supplierId.length() - 2);
        }
        return (namePart + idPart).toUpperCase();
    }

    @Override
    public String toString() {
        return String.format("Supplier ID: %s\nSupplier Ref: %s\nName: %s\nPhone: %s\nCity: %s",
                getSupplierId(), getSupplierRef(), getName(), getPhone(), getCity());
    }
}
