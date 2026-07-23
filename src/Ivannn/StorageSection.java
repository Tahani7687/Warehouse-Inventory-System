package Ivannn;

// Storage section details.
public class StorageSection {

    private String sectionId;
    private String label;
    private int capacity;
    private InventoryItem[] items;
    // empty constructor
    public StorageSection() {
        this("", "", 0);
    }
    /**
     * Full constructor
     * @param sectionId the section id
     * @param label the label
     * @param capacity the capacity
     * @param items the items array
     */
   public StorageSection(String sectionId, String label, int capacity) {

    setSectionId(sectionId);
    setLabel(label);
    setCapacity(capacity);
    this.items = new InventoryItem[capacity];
}

    public String getSectionId() {
        return sectionId;
    }

    public void setSectionId(String sectionId) {
        this.sectionId = sectionId.trim();
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label.trim();
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }
        this.capacity = capacity;
    }

    public InventoryItem[] getItems() {
        return items;
    }

    public void setItems(InventoryItem[] items) {
        this.items = items;
    }

    /**
     * Counts occupied slots
     * @return the occupied slots
     */
    public int countOccupiedSlots() {
        int count = 0;
        for (int i = 0; i < items.length; i++) {
            if (items[i] != null) {
                count++;
            }
        }
        return count;
    }

    /**
     * Checks if the section is full
     * @return true if full
     */
    public boolean isFull() {
        return countOccupiedSlots() >= capacity;
    }

    @Override
    public String toString() {
        return String.format("Section ID: %s\nLabel: %s\nCapacity: %d\nOccupied Slots: %d",
                getSectionId(), getLabel(), getCapacity(), countOccupiedSlots());
    }
}
