package inventory;

public class NonPerishableItem extends Item {

    public NonPerishableItem(String name, int itemId, int quantity) {
        super(name, itemId, quantity);
    }

    @Override
    public void removeStock(int quantity) {
        System.out.println("Non-Perishable Item Removal:");
        super.removeStock(quantity);
    }
}
