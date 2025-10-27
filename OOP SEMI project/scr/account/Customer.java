package account;

import order.Order;
import java.util.ArrayList;
import java.util.List;

public class Customer {
    private static int nextId = 1;
    private int id;
    private String username;
    private String password;
    private String fullName;
    private String phone;
    private String address;
    private List<Order> orderHistory;

    public Customer(String username, String password, String fullName, String phone, String address) {
        this.id = nextId++;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.phone = phone;
        this.address = address;
        this.orderHistory = new ArrayList<>();
    }

    public Customer(int id, String username, String password, String fullName, String phone, String address) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.phone = phone;
        this.address = address;
        this.orderHistory = new ArrayList<>();
    }

    public String toFileString() {
        return String.format("%d,%s,%s,%s,%s,%s",
                id, username, password, fullName, phone, address);
    }

    public void showProfile() {
        System.out.println("--- Thông tin tài khoản ---");
        System.out.println("ID: " + id);
        System.out.println("Tên đăng nhập: " + username);
        System.out.println("Họ tên: " + fullName);
        System.out.println("SĐT: " + phone);
        System.out.println("Địa chỉ: " + address);
        System.out.println("-------------------------");
    }

    public void showOrderHistory() {
        if (orderHistory.isEmpty()) {
            System.out.println(">> Bạn chưa có đơn hàng nào.");
            return;
        }
        System.out.println("--- Lịch sử mua hàng ---");
        for (Order order : orderHistory) {
            order.showDetails();
        }
    }

    public void addOrder(Order order) {
        this.orderHistory.add(order);
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public List<Order> getOrderHistory() { return orderHistory; }

    public static void updateNextId(int id) {
        if (id >= nextId) {
            nextId = id + 1;
        }
    }
}
