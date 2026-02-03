package cs6310.group40.groceryexpress.domain;

public class ItemLine {
    private final int quantity;
    private final int unitPrice;
    private final Item item;


    public ItemLine(Item item, int quantity, int unitPrice) {
        this.item = item;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getUnitPrice() {
        return unitPrice;
    }

    public Item getItem() {
        return item;
    }

    public int getWeight(){
        return quantity * item.getItemWeight();
    }

    public int getCost(){
        return quantity * unitPrice;
    }

    @Override
    public String toString() {
        return "item_name:" + item.getItemName() +
                ",total_quantity:" + quantity +
                ",total_cost:" + getCost() +
                ",total_weight:" + getWeight();
    }
}
