package order;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int nextId = 1;
    private int id;
    private int customerId;
    private LocalDate date;
    private List<OrderItem> items;
    private double totalPrice;
    private String paymentMethod; // Thêm từ ThanhToan.java

    public Order(int customerId, String paymentMethod) { // Cập nhật
        this.id = nextId++;
        this.customerId = customerId;
        this.date = LocalDate.now();
        this.items = new ArrayList<>();
        this.totalPrice = 0;
        this.paymentMethod = paymentMethod; // Cập nhật
    }

    public Order(int id, int customerId, LocalDate date, double totalPrice, String paymentMethod) { // Cập nhật
        this.id = id;
        this.customerId = customerId;
        this.date = date;
        this.totalPrice = totalPrice;
        this.items = new ArrayList<>();
        this.paymentMethod = paymentMethod; // Cập nhật
    }

    public void addItem(OrderItem item) {
        items.add(item);
        recalculateTotalPrice();
    }

    public void recalculateTotalPrice() {
        this.totalPrice = 0;
        for (OrderItem item : items) {
            this.totalPrice += item.getTotalPrice();
        }
    }

    public void showDetails() {
        System.out.printf("--- Đơn hàng ID: %d | Ngày: %s | PTTT: %s | Tổng tiền: %,.0f VND ---\n",
                id, date.toString(), paymentMethod, totalPrice); // Cập nhật
        for (OrderItem item : items) {
            System.out.printf("    > SP: %-20s (ID: %d) | SL: %d | Đơn giá: %,.0f\n",
                    item.getProductName(), item.getProductId(), item.getQuantity(), item.getUnitPrice());
        }
    }

    public String toFileString() {
        return String.format("%d,%d,%s,%.0f,%s",
                id, customerId, date.toString(), totalPrice, paymentMethod); // Cập nhật
    }

    public int getId() { return id; }
    public int getCustomerId() { return customerId; }
    public List<OrderItem> getItems() { return items; }
    public double getTotalPrice() { return totalPrice; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; } // Thêm

    public static void updateNextId(int id) {
        if (id >= nextId) {
            nextId = id + 1;
        }
    }
}