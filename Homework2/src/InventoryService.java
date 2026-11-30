
public class InventoryService {

    private boolean stockAvailable;

    public InventoryService() {
        this.stockAvailable = true;
    }

    public InventoryService(boolean stockAvailable) {
        this.stockAvailable = stockAvailable;
    }

    public boolean checkStock(Order order) {

        System.out.println("Checking inventory for Order #" + order.getId());

        if (!stockAvailable) {
            System.out.println("❌ Purchase failed: Product is out of stock");
            return false;
        }

        System.out.println("✅ Product is available");
        return true;
    }

    public void setStockAvailable(boolean available) {
        this.stockAvailable = available;
    }
}
