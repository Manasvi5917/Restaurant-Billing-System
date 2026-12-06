import java.util.ArrayList;

public class RestaurantBilling {

    private ArrayList<BillItem> billItems;

    public RestaurantBilling() {
        billItems = new ArrayList<>();
    }

    public void addItem(FoodItem foodItem, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be greater than zero."
            );
        }

        for (BillItem item : billItems) {

            if (item.getFoodItem().getName()
                    .equals(foodItem.getName())) {

                int newQuantity = item.getQuantity() + quantity;

                billItems.remove(item);

                billItems.add(
                    new BillItem(foodItem, newQuantity)
                );

                return;
            }
        }

        billItems.add(new BillItem(foodItem, quantity));
    }

    public ArrayList<BillItem> getBillItems() {
        return billItems;
    }

    public double calculateTotal() {

        double total = 0;

        for (BillItem item : billItems) {
            total += item.getTotal();
        }

        return total;
    }

    public void clearBill() {
        billItems.clear();
    }
}