package Ivannn;

import java.util.ArrayList;

// Warehouse manager.
public class InventoryManager {
   

    private ArrayList<InventoryItem> items;
    private ArrayList<RestockOrder> orders;

    // empty constructor
    public InventoryManager() {
        this.items = new ArrayList<InventoryItem>();
        this.orders = new ArrayList<RestockOrder>();
    }

    public ArrayList<InventoryItem> getItems() {
        return items;
    }

    public void setItems(ArrayList<InventoryItem> items) {
        this.items = items;
    }

    public ArrayList<RestockOrder> getOrders() {
        return orders;
    }

    public void setOrders(ArrayList<RestockOrder> orders) {
        this.orders = orders;
    }

    public void addItem(InventoryItem item) {
        items.add(item);
    }

    public void removeItem(InventoryItem item) {
        items.remove(item);
    }

    public void addOrder(RestockOrder order) {
        orders.add(order);
    }

    public void removeOrder(RestockOrder order) {
        orders.remove(order);
    }

    public InventoryItem findByItemId(String itemId) {
        for (InventoryItem item : items) {
            if (item.getItemId().equalsIgnoreCase(itemId)) {
                return item;
            }
        }
        return null;
    }

    public RestockOrder findByOrderId(String orderId) {
        for (RestockOrder order : orders) {
            if (order.getOrderId().equalsIgnoreCase(orderId)) {
                return order;
            }
        }
        return null;
    }

    public String displayAllItems() {
        String result = "";
        for (InventoryItem item : items) {
            result += item + "\n------------------------------------------\n";
        }
        return result;
    }

    public String displayAllOrders() {
        String result = "";
        for (RestockOrder order : orders) {
            result += order + "\n==========================================\n";
        }
        return result;
    }

    public String displayByType(String type) {
        String result = "";
        for (InventoryItem item : items) {
            if (item.getClass().getSimpleName().equalsIgnoreCase(type)) {
                result += item + "\n------------------------------------------\n";
            }
        }
        return result;
    }

    public String searchItems(String keyword) {
        String result = "";
        String word = keyword.toLowerCase();
        for (InventoryItem item : items) {
            if (item.getName().toLowerCase().contains(word)
                    || item.getWarehouseCode().toLowerCase().contains(word)) {
                result += item + "\n------------------------------------------\n";
            }
        }
        return result;
    }

    public double calculateTotalOrderCost() {
        double total = 0;
        for (RestockOrder order : orders) {
            total += order.calculateOrderTotal();
        }
        return total;
    }
}
