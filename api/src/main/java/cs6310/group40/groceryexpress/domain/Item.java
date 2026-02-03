package cs6310.group40.groceryexpress.domain;

public class Item {

    private final String itemName;

    private final int itemWeight;

    public Item(String itemName, int itemWeight) {
        this.itemName = itemName;
        this.itemWeight = itemWeight;
    }

    public String getItemName() {
        return itemName;
    }

    public int getItemWeight() {
        return itemWeight;
    }

    @Override
    public String toString() {
        return itemName + "," + itemWeight;
    }
}
