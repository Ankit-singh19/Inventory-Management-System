package inventory;

public class PerishableItem extends Item {

    public PerishableItem(String name, int itemId, int quantity) {
        super(name, itemId, quantity);
    }

    @Override
    public void removeStock(int quantity) {
        System.out.println("Perishable Item Removal:");
        super.removeStock(quantity);
    }
}
