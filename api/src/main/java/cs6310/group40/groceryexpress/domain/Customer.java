package cs6310.group40.groceryexpress.domain;

public class Customer extends User{
    private int rating;
    private int credit;
    private int costOfPendingOrders;
    private final int coordX;
    private final int coordY;


    public Customer(String account, String firstName, String lastName, String phone, int rating, int credit, int coordX, int coordY) {
        super(account, firstName, lastName, phone);
        this.rating = rating;
        this.credit = credit;
        this.coordX = coordX;
        this.coordY = coordY;
        costOfPendingOrders = 0;
    }

    public void addItemCost(int itemLineCost){
        costOfPendingOrders += itemLineCost;
    }

    public void cancelOrderPayment(int orderCost){
        costOfPendingOrders -= orderCost;
    }

    public void updateOnPurchase(int orderCost) {

        costOfPendingOrders -= orderCost;
        credit -= orderCost;
    }

    public boolean isAbleToPay(int itemLinePrice){
        return (credit - costOfPendingOrders) >= itemLinePrice;
    }

    public int getCoordX() {
        return coordX;
    }

    public int getCoordY() {
        return coordY;
    }

    @Override
    public String toString() {
        return super.toString() +
                ",rating:" + rating + ",credit:" + credit;
    }

    public void receiveMoneyForReturn(int moneyForReturn) {
        credit += moneyForReturn;
    }
}
