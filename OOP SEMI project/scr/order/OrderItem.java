package order;

public class OrderItem {
    private int productId;
    private String productName;
    private int quantity;
    private double unitPrice;

    public OrderItem(int productId, String productName, int quantity, double unitPrice) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }

    public double getTotalPrice() {
        return unitPrice * quantity;
    }

    public String toFileString(int orderId) {
        return String.format("%d,%d,%s,%d,%.0f",
                orderId, productId, productName, quantity, unitPrice);
    }
}
