package Ivannn;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Formatter;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

// Console warehouse system.
public class Main {

    public static InventoryManager system = new InventoryManager();
    public static StorageSection storageSection = new StorageSection("SEC-01", "Main Section", 10);
    public static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;
        fillList();
        System.out.println("**** Welcome To Warehouse Inventory System ****");
        do {
            try {
                menu();
                choice = Integer.parseInt(input.nextLine().trim());
                switch (choice) {
                    case 1:
                        System.out.println(system.displayAllItems());
                        break;
                    case 2:
                        addNewItem();
                        break;
                    case 3:
                        searchItem();
                        break;
                    case 4:
                        removeSectionItem();
                        break;
                    case 5:
                        displaySectionItems();
                        break;
                    case 6:
                        createRestockOrder();
                        break;
                    case 7:
                        displayOrders();
                        break;
                    case 8:
                        writeText();
                        break;
                    case 9:
                        readText();
                        break;
                    case 10:
                        runGui();
                        break;
                    case 11:
                        System.out.println("Thank you!");
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            } catch (InputMismatchException ex) {
                System.err.println("Invalid input");
                input.nextLine();
            } catch (NullPointerException ex) {
                System.err.println(ex);
            } catch (ClassCastException ex) {
                System.err.println(ex);
            } catch (ArrayIndexOutOfBoundsException ex) {
                System.err.println(ex);
            } catch (Exception ex) {
                System.err.println(ex);
            }
        } while (choice != 11);
    }

    // Prints the menu.
    public static void menu() {
        System.out.print(
                "\n1.  Display all items.\n"
                + "2.  Add new item.\n"
                + "3.  Search item.\n"
                + "4.  Remove item from "
                        + "section.\n"
                + "5.  Display section items.\n"
                + "6.  Create restock order.\n"
                + "7.  Display orders.\n"
                + "8.  Save orders.\n"
                + "9.  Read orders.\n"
                + "10. Open GUI.\n"
                + "11. Exit.\n"
                + ">> ");
    }

    // Fills the system with sample data.
    public static void fillList() {
        InventoryItem item1 = new ElectronicsItem("E-101", "Printer", 5, 850.0, "WH-A1", 24, 220);
        InventoryItem item2 = new FoodItem("F-201", "Frozen Fish", 12, 45.5, "WH-C2", "15/12/2026", true);
        InventoryItem item3 = new FurnitureItem("FU-301", "Office Desk", 4, 320.0, "WH-B1", "Wood", true);
        InventoryItem item4 = new FragileElectronics("E-401", "Medical Scanner", 2, 2200.0, "WH-A3", 36, 220, 5, 150.0);

        system.addItem(item1);
        system.addItem(item2);
        system.addItem(item3);
        system.addItem(item4);

        appendSectionItem(item1);
        appendSectionItem(item2);
        appendSectionItem(item3);

        Supplier supplier1 = new Supplier("S-101", "Tech Zone", "0551234567", "Riyadh");
        Supplier supplier2 = new Supplier("S-102", "Fresh Sea", "0557654321", "Jeddah");

        system.addOrder(new RestockOrder("RO-01", "01/05/2026", 20, 5000.0, supplier1));
        system.addOrder(new RestockOrder("RO-02", "02/05/2026", 15, 1200.0, supplier2));
    }

    // Adds a new item.
    public static void addNewItem() {
        int type = readIntInRange("Choose item type (1 Electronics, 2 Food, 3 Furniture, 4 Fragile Electronics): ", 1, 4);
        String itemId = readCode("Enter item id: ", 2, 12);
        String name = readName("Enter item name: ");
        int quantity = readPositiveInt("Enter quantity: ");
        double unitPrice = readPositiveDouble("Enter unit price: ");
        String warehouseCode = readCode("Enter warehouse code: ", 2, 10);
        InventoryItem item;

        if (type == 1) {
            int warrantyMonths = readPositiveInt("Enter warranty months: ");
            int voltage = readPositiveInt("Enter voltage: ");
            item = new ElectronicsItem(itemId, name, quantity, unitPrice, warehouseCode, warrantyMonths, voltage);
        } else if (type == 2) {
            String expiryDate = readDate("Enter expiry date (DD/MM/YYYY): ");
            boolean refrigerated = readBoolean("Is it refrigerated (true/false): ");
            item = new FoodItem(itemId, name, quantity, unitPrice, warehouseCode, expiryDate, refrigerated);
        } else if (type == 3) {
            String material = readName("Enter material: ");
            boolean assembled = readBoolean("Is it assembled (true/false): ");
            item = new FurnitureItem(itemId, name, quantity, unitPrice, warehouseCode, material, assembled);
        } else {
            int warrantyMonths = readPositiveInt("Enter warranty months: ");
            int voltage = readPositiveInt("Enter voltage: ");
            int fragileLevel = readPositiveInt("Enter fragile level: ");
            double insuranceFee = readPositiveDouble("Enter insurance fee: ");
            item = new FragileElectronics(itemId, name, quantity, unitPrice, warehouseCode,
                    warrantyMonths, voltage, fragileLevel, insuranceFee);
        }

        system.addItem(item);
        appendSectionItem(item);
        System.out.println("Item added successfully.");
    }

    // Searches for an item.
    public static void searchItem() {
        String keyword = readWordText("Enter search keyword: ", 2, 30);
        String result = system.searchItems(keyword);
        if (result.length() == 0) {
            System.out.println("No items found.");
        } else {
            System.out.println(result);
        }
    }

    // Removes an item from the section array.
    public static void removeSectionItem() {
        String itemId = readCode("Enter item id to remove from section: ", 2, 12);
        InventoryItem[] items = storageSection.getItems();
        int index = -1;
        for (int i = 0; i < items.length; i++) {
            if (items[i] != null && items[i].getItemId().equalsIgnoreCase(itemId)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Item not found in section.");
            return;
        }
        InventoryItem[] newItems = new InventoryItem[items.length - 1];
        int j = 0;
        for (int i = 0; i < items.length; i++) {
            if (i != index) {
                newItems[j] = items[i];
                j++;
            }
        }
        storageSection.setItems(newItems);
        System.out.println("Item removed from section.");
    }

    // Displays section items.
    public static void displaySectionItems() {
        InventoryItem[] items = storageSection.getItems();
        if (items.length == 0) {
            System.out.println("No items in this section.");
            return;
        }
        for (int i = 0; i < items.length; i++) {
            if (items[i] != null) {
                System.out.println(items[i]);
                if (items[i] instanceof FragileElectronics) {
                    System.out.println(((FragileElectronics) items[i]).packForDelivery());
                }
                System.out.println("------------------------------------------");
            }
        }
        System.out.println(storageSection);
    }

    // Creates a restock order.
    public static void createRestockOrder() {
        String orderId = readCode("Enter order id: ", 2, 12);
        String orderDate = readDate("Enter order date (DD/MM/YYYY): ");
        int itemCount = readPositiveInt("Enter item count: ");
        double totalCost = readPositiveDouble("Enter total cost: ");
        String supplierId = readCode("Enter supplier id: ", 2, 12);
        String supplierName = readName("Enter supplier name: ");
        String phone = readSaudiPhone("Enter supplier phone: ");
        String city = readName("Enter supplier city: ");

        Supplier supplier = new Supplier(supplierId, supplierName, phone, city);
        RestockOrder order = new RestockOrder(orderId, orderDate, itemCount, totalCost, supplier);
        system.addOrder(order);
        System.out.println("Restock order created.");
    }

    // Displays all orders.
    public static void displayOrders() {
        String result = system.displayAllOrders();
        if (result.length() == 0) {
            System.out.println("No orders available.");
        } else {
            System.out.println(result);
            System.out.printf("Total Order Cost: %.2f%n", system.calculateTotalOrderCost());
        }
    }

    // Runs the GUI.
    public static void runGui() {
        try {
            GUI.main(null);
        } catch (Exception ex) {
            System.out.println("Unable to open GUI.");
        }
    }

    // Appends an item to the section array.
    private static void appendSectionItem(InventoryItem item) {
        InventoryItem[] oldItems = storageSection.getItems();
        InventoryItem[] newItems = new InventoryItem[oldItems.length + 1];
        for (int i = 0; i < oldItems.length; i++) {
            newItems[i] = oldItems[i];
        }
        newItems[newItems.length - 1] = item;
        storageSection.setItems(newItems);
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.length() == 0) {
                System.out.println("Enter a number.");
                continue;
            }
            boolean valid = true;
            for (int i = 0; i < text.length(); i++) {
                if (!Character.isDigit(text.charAt(i))) {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                System.out.println("Enter digits only.");
                continue;
            }
            int value = Integer.parseInt(text);
            if (value <= 0) {
                System.out.println("Value must be greater than 0.");
                continue;
            }
            return value;
        }
    }

    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = readPositiveInt(prompt);
            if (value < min || value > max) {
                System.out.println("Value must be within the allowed range.");
            } else {
                return value;
            }
        }
    }

    private static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.length() == 0) {
                System.out.println("Enter a number.");
                continue;
            }
            int dots = 0;
            boolean valid = true;
            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);
                if (ch == '.') {
                    dots++;
                    if (dots > 1) {
                        valid = false;
                        break;
                    }
                } else if (!Character.isDigit(ch)) {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                System.out.println("Enter a valid decimal number.");
                continue;
            }
            double value = Double.parseDouble(text);
            if (value <= 0) {
                System.out.println("Value must be greater than 0.");
                continue;
            }
            return value;
        }
    }

    private static boolean readBoolean(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.equalsIgnoreCase("true")) {
                return true;
            }
            if (text.equalsIgnoreCase("false")) {
                return false;
            }
            System.out.println("Enter true or false only.");
        }
    }

    private static String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.length() < 2 || text.length() > 50) {
                System.out.println("Length must be between 2 and 50 characters.");
                continue;
            }
            boolean valid = true;
            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);
                if (!Character.isLetter(ch) && ch != ' ') {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                System.out.println("Use English letters and spaces only.");
                continue;
            }
            return text;
        }
    }

    private static String readSaudiPhone(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.length() != 10) {
                System.out.println("Phone must be exactly 10 digits.");
                continue;
            }
            boolean valid = true;
            for (int i = 0; i < text.length(); i++) {
                if (!Character.isDigit(text.charAt(i))) {
                    valid = false;
                    break;
                }
            }
            if (!valid || !text.startsWith("05")) {
                System.out.println("Phone must start with 05 and contain digits only.");
                continue;
            }
            return text;
        }
    }

    private static String readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.length() != 10) {
                System.out.println("Date must be in DD/MM/YYYY format.");
                continue;
            }
            boolean valid = true;
            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);
                if (i == 2 || i == 5) {
                    if (ch != '/') {
                        valid = false;
                        break;
                    }
                } else if (!Character.isDigit(ch)) {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                System.out.println("Date must be in DD/MM/YYYY format.");
                continue;
            }
            int day = Integer.parseInt(text.substring(0, 2));
            int month = Integer.parseInt(text.substring(3, 5));
            int year = Integer.parseInt(text.substring(6));
            if (month < 1 || month > 12 || year < 2020 || year > 2035) {
                System.out.println("Enter a valid month and year.");
                continue;
            }
            int maxDay = 31;
            if (month == 4 || month == 6 || month == 9 || month == 11) {
                maxDay = 30;
            } else if (month == 2) {
                maxDay = 29;
            }
            if (day < 1 || day > maxDay) {
                System.out.println("Enter a valid day for that month.");
                continue;
            }
            return text;
        }
    }

    private static String readCode(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.length() < min || text.length() > max) {
                System.out.println("Length is out of allowed range.");
                continue;
            }
            boolean valid = true;
            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);
                if (!Character.isLetterOrDigit(ch) && ch != '-') {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                System.out.println("Use letters, digits, or - only.");
                continue;
            }
            return text.toUpperCase();
        }
    }

    private static String readWordText(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.length() < min || text.length() > max) {
                System.out.println("Length is out of allowed range.");
                continue;
            }
            boolean valid = true;
            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);
                if (!Character.isLetterOrDigit(ch) && ch != ' ') {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                System.out.println("Use letters, digits, and spaces only.");
                continue;
            }
            return text;
        }
    }

    /**
     * Saves all orders to the text file.
     */
    public static void writeText() {
        try {
            Formatter output = new Formatter("display.txt");
            if (system.getOrders().isEmpty()) {
                System.out.println("No orders yet.");
            } else {
                for (RestockOrder ele : system.getOrders()) {
                    output.format(ele.toString() + "\n");
                    output.format("\n---------------------------------------------\n");
                }
                System.out.println("All orders saved to the text file display.txt");
            }
            output.close();
        } catch (SecurityException ex) {
            System.err.println("You do not have write access to this file.");
            System.err.println(ex);
        } catch (FileNotFoundException ex) {
            System.err.println("Error opening or creating file.");
            System.err.println(ex);
        }
    }

    /**
     * Reads the text file line by line and prints each line.
     */
    public static void readText() {
        try {
            Scanner fileIn = new Scanner(new File("warehouse_orders.txt"));
            while (fileIn.hasNextLine()) {
                System.out.println(fileIn.nextLine());
            }
            fileIn.close();
        } catch (FileNotFoundException ex) {
            System.err.println("Error opening or creating file.");
            System.err.println(ex);
        } catch (NoSuchElementException ex) {
            System.err.println("File improperly formed.");
            System.err.println(ex);
        } catch (IllegalStateException ex) {
            System.err.println("Error reading from file.");
            System.err.println(ex);
        }
    }
}
