package inventory;

public abstract class InventoryEntity {
    protected String name;
    protected int itemId;

    public InventoryEntity(String name, int itemId) {
        this.name = name;
        this.itemId = itemId;
    }

    public abstract void showDetails();
}
