package inventory;

public class Item extends InventoryEntity implements StockOperations, Auditable {

    protected int quantity;

    public Item(String name, int itemId, int quantity) {
        super(name, itemId);
        this.quantity = quantity;
    }

    @Override
    public void addStock(int quantity) {
        this.quantity += quantity;
        System.out.println("Added stock: " + quantity);
        DBHelper.updateQuantity(this.itemId, this.quantity);
    }

    @Override
    public void removeStock(int quantity) {
        if (this.quantity >= quantity) {
            this.quantity -= quantity;
            System.out.println("Removed stock: " + quantity);
            DBHelper.updateQuantity(this.itemId, this.quantity);
        } else {
            System.out.println("Insufficient stock!");
        }
    }

    @Override
    public void showDetails() {
        System.out.println("\n--- Item Details ---");
        System.out.println("Name: " + name);
        System.out.println("ID: " + itemId);
        System.out.println("Quantity: " + quantity);
    }
}
