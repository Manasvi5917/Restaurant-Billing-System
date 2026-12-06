public class BillItem {

    private FoodItem foodItem;
    private int quantity;

    public BillItem(FoodItem foodItem, int quantity) {
        this.foodItem = foodItem;
        this.quantity = quantity;
    }

    public FoodItem getFoodItem() {
        return foodItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal() {
        return foodItem.getPrice() * quantity;
    }
}