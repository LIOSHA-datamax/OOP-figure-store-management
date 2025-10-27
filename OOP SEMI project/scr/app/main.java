package app;

import product.Product;
import product.ScaleModel;
import product.PaintTool;
import product.AnimeModel;
import product.HeroModel;
import inventory.StoreManager;
import account.Customer;
import account.CustomerManager;
import order.Order;
import order.OrderItem;
import database.FileManager;
import common.Utils;
import employee.NhanVien; // Thêm import
import employee.QuanLyNhanVien; // Thêm import

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main {
    private static StoreManager productManager = new StoreManager();
    private static CustomerManager customerManager = new CustomerManager();
    private static QuanLyNhanVien employeeManager = new QuanLyNhanVien(); // Thêm
    private static FileManager fileManager = new FileManager();
    private static Scanner scanner = new Scanner(System.in);

    private static final String PRODUCTS_FILE = "products.txt";
    private static final String CUSTOMERS_FILE = "customers.txt";
    private static final String ORDERS_FILE = "orders.txt";
    private static final String ORDER_ITEMS_FILE = "order_items.txt";
    private static final String EMPLOYEES_FILE = "employees.txt"; // Thêm

    private static Customer currentCustomer = null;

    public static void main(String[] args) {
        loadData();

        boolean running = true;
        while (running) {
            showMainMenu();
            int choice = Utils.getIntInput(scanner, "Vui lòng chọn: ");
            switch (choice) {
                case 1:
                    showAdminMenu();
                    break;
                case 2:
                    handleLogin();
                    if (currentCustomer != null) {
                        showCustomerMenu();
                    }
                    break;
                case 3:
                    handleRegister();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println(">> Lựa chọn không hợp lệ.");
            }
        }

        saveData();
        scanner.close();
        System.out.println(">> Đã thoát chương trình.");
    }

    private static void showMainMenu() {
        System.out.println("\n--- HỆ THỐNG CỬA HÀNG MÔ HÌNH ---");
        System.out.println("1. Đăng nhập (Admin)");
        System.out.println("2. Đăng nhập (Khách hàng)");
        System.out.println("3. Đăng ký (Khách hàng mới)");
        System.out.println("0. Thoát và Lưu");
        System.out.println("---------------------------------");
    }

    private static void showAdminMenu() {
        System.out.print("Nhập mật khẩu admin (mặc định 'admin'): ");
        String pass = scanner.nextLine();
        if (!pass.equals("admin")) {
            System.out.println(">> Sai mật khẩu!");
            return;
        }

        System.out.println(">> Đăng nhập Admin thành công!");
        boolean adminRunning = true;
        while (adminRunning) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Quản lý Sản phẩm");
            System.out.println("2. Quản lý Nhân viên"); // Cập nhật
            System.out.println("0. Đăng xuất");

            int choice = Utils.getIntInput(scanner, "Chọn chức năng: ");
            switch (choice) {
                case 1: showProductMenu(); break; // Cập nhật
                case 2: showEmployeeMenu(); break; // Cập nhật
                case 0: adminRunning = false; break;
                default: System.out.println(">> Lựa chọn không hợp lệ.");
            }
        }
    }

    // --- (Mới) Menu con cho Admin
    private static void showProductMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- ADMIN - QUẢN LÝ SẢN PHẨM ---");
            System.out.println("1. Xem tất cả sản phẩm");
            System.out.println("2. Thêm sản phẩm mới");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("0. Quay lại Menu Admin");

            int choice = Utils.getIntInput(scanner, "Chọn chức năng: ");
            switch (choice) {
                case 1: productManager.showAllProducts(); break;
                case 2: addNewProduct(); break;
                case 3: updateProduct(); break;
                case 4: deleteProduct(); break;
                case 0: running = false; break;
                default: System.out.println(">> Lựa chọn không hợp lệ.");
            }
        }
    }

    // --- (Mới) Menu con cho Admin
    private static void showEmployeeMenu() {
        boolean running = true;
        while(running) {
            System.out.println("\n--- ADMIN - QUẢN LÝ NHÂN VIÊN ---");
            System.out.println("1. Thêm nhân viên");
            System.out.println("2. Hiển thị danh sách nhân viên");
            System.out.println("3. Tìm nhân viên theo mã");
            System.out.println("4. Xóa nhân viên");
            System.out.println("5. Sửa thông tin nhân viên");
            System.out.println("0. Quay lại Menu Admin");
            System.out.print("Chọn chức năng: ");

            int choice = Utils.getIntInput(scanner, "Chọn chức năng: ");
            switch (choice) {
                case 1:
                    employeeManager.them(scanner);
                    break;
                case 2:
                    employeeManager.hienThi();
                    break;
                case 3:
                    System.out.print("Nhập mã nhân viên cần tìm: ");
                    NhanVien nv = employeeManager.tim(scanner.nextLine());
                    if (nv != null) {
                        System.out.println("--- Kết quả tìm kiếm ---");
                        nv.inThongTin();
                    } else {
                        System.out.println(" Không tìm thấy nhân viên!");
                    }
                    break;
                case 4:
                    System.out.print("Nhập mã nhân viên cần xóa: ");
                    employeeManager.xoa(scanner.nextLine());
                    break;
                case 5:
                    employeeManager.sua(scanner);
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Không hợp lệ!");
            }
        }
    }

    private static void handleLogin() {
        System.out.print("Nhập tên đăng nhập: ");
        String user = scanner.nextLine();
        System.out.print("Nhập mật khẩu: ");
        String pass = scanner.nextLine();
        currentCustomer = customerManager.login(user, pass);
    }

    private static void handleRegister() {
        System.out.println("--- Đăng ký tài khoản mới ---");
        System.out.print("Nhập tên đăng nhập (không dấu, viết liền): ");
        String user = scanner.nextLine();
        System.out.print("Nhập mật khẩu: ");
        String pass = scanner.nextLine();
        System.out.print("Nhập họ tên đầy đủ: ");
        String fullName = scanner.nextLine();
        System.out.print("Nhập SĐT: ");
        String phone = scanner.nextLine();
        System.out.print("Nhập địa chỉ: ");
        String address = scanner.nextLine();

        customerManager.register(user, pass, fullName, phone, address);
        fileManager.saveCustomers(CUSTOMERS_FILE, customerManager.getCustomerList());
    }

    private static void showCustomerMenu() {
        boolean customerRunning = true;
        while (customerRunning) {
            System.out.println("\n--- CHÀO MỪNG, " + currentCustomer.getUsername() + " ---");
            System.out.println("1. Xem danh sách sản phẩm (Mua hàng)");
            System.out.println("2. Xem thông tin cá nhân");
            System.out.println("3. Xem lịch sử đơn hàng");
            System.out.println("0. Đăng xuất");

            int choice = Utils.getIntInput(scanner, "Chọn chức năng: ");
            switch (choice) {
                case 1: handleCreateOrder(); break;
                case 2: currentCustomer.showProfile(); break;
                case 3: currentCustomer.showOrderHistory(); break;
                case 0:
                    customerRunning = false;
                    currentCustomer = null;
                    System.out.println(">> Đã đăng xuất.");
                    break;
                default: System.out.println(">> Lựa chọn không hợp lệ.");
            }
        }
    }

    private static void handleCreateOrder() {
        productManager.showAllProducts();
        if (productManager.getProductList().isEmpty()) return;

        Order newOrder = new Order(currentCustomer.getId(), "");

        while (true) {
            int id = Utils.getIntInput(scanner, "Nhập ID sản phẩm muốn mua (nhập 0 để thanh toán): ");
            if (id == 0) break;

            Product product = productManager.findProductById(id);
            if (product == null) {
                System.out.println(">> Không tìm thấy sản phẩm.");
                continue;
            }

            int qty = Utils.getIntInput(scanner, "Nhập số lượng (hiện có " + product.getQuantity() + "): ");
            if (qty <= 0) {
                System.out.println(">> Số lượng không hợp lệ.");
                continue;
            }
            if (qty > product.getQuantity()) {
                System.out.println(">> Không đủ hàng (chỉ còn " + product.getQuantity() + ").");
                continue;
            }

            OrderItem item = new OrderItem(product.getId(), product.getName(), qty, product.getPrice());
            newOrder.addItem(item);

            product.setQuantity(product.getQuantity() - qty);
            System.out.println(">> Đã thêm '" + product.getName() + "' vào giỏ.");
        }

        if (newOrder.getItems().isEmpty()) {
            System.out.println(">> Đơn hàng rỗng, đã hủy.");
        } else {
            System.out.print("Chọn phương thức thanh toán (Tien mat, The, Chuyen khoan): ");
            String paymentMethod = scanner.nextLine();
            if(paymentMethod.isEmpty()) paymentMethod = "Tien mat";

            newOrder.setPaymentMethod(paymentMethod);
            newOrder.recalculateTotalPrice();
            currentCustomer.addOrder(newOrder);
            System.out.println(">> Đã tạo đơn hàng thành công!");
            newOrder.showDetails();
            saveData();
        }
    }

    private static void addNewProduct() {
        System.out.println("Chọn loại sản phẩm:");
        System.out.println("1. Mô hình (Scale Model)");
        System.out.println("2. Dụng cụ (Paint/Tool)");
        System.out.println("3. Mô hình Anime (Anime Model)");
        System.out.println("4. Mô hình Hero (Hero Model)");
        int type = Utils.getIntInput(scanner, "Lựa chọn của bạn: ");

        try {
            System.out.print("Nhập tên sản phẩm: ");
            String name = scanner.nextLine();
            System.out.print("Nhập giá: ");
            double price = Double.parseDouble(scanner.nextLine());
            System.out.print("Nhập số lượng: ");
            int quantity = Integer.parseInt(scanner.nextLine());

            if (type == 1) {
                System.out.print("Nhập tỷ lệ (vd: 1:144): ");
                String scale = scanner.nextLine();
                System.out.print("Nhập hãng (vd: Bandai): ");
                String brand = scanner.nextLine();
                ScaleModel model = new ScaleModel(name, price, quantity, scale, brand);
                productManager.addProduct(model);
            } else if (type == 2) {
                System.out.print("Nhập loại dụng cụ (vd: Sơn, Kìm): ");
                String toolType = scanner.nextLine();
                System.out.print("Nhập màu (bỏ trống nếu không có): ");
                String color = scanner.nextLine();
                PaintTool tool = new PaintTool(name, price, quantity, toolType, color);
                productManager.addProduct(tool);
            } else if (type == 3) {
                System.out.print("Nhập tên Anime: ");
                String animeName = scanner.nextLine();
                System.out.print("Nhập tên Nhân vật: ");
                String charName = scanner.nextLine();
                AnimeModel model = new AnimeModel(name, price, quantity, animeName, charName);
                productManager.addProduct(model);
            } else if (type == 4) {
                System.out.print("Nhập tên Hero: ");
                String heroName = scanner.nextLine();
                System.out.print("Nhập tên Vũ trụ (vd: Marvel, DC): ");
                String universe = scanner.nextLine();
                HeroModel model = new HeroModel(name, price, quantity, heroName, universe);
                productManager.addProduct(model);
            }
            else {
                System.out.println(">> Loại sản phẩm không hợp lệ.");
            }
        } catch (NumberFormatException e) {
            System.out.println(">> Lỗi: Nhập sai định dạng số.");
        }
    }

    private static void updateProduct() {
        int id = Utils.getIntInput(scanner, "Nhập ID sản phẩm cần cập nhật: ");
        productManager.updateProduct(id, scanner);
    }

    private static void deleteProduct() {
        int id = Utils.getIntInput(scanner, "Nhập ID sản phẩm cần xóa: ");
        productManager.deleteProduct(id);
    }

    private static void loadData() {
        // 1. Tải Sản phẩm
        List<Product> products = fileManager.loadProducts(PRODUCTS_FILE);
        // (Mới) Khởi tạo dữ liệu mẫu nếu file rỗng
        if (products.isEmpty()) {
            initDefaultProducts();
            products = productManager.getProductList(); // Lấy lại danh sách đã thêm
        } else {
            productManager.setProductList(products);
        }

        // 2. Tải Khách hàng
        List<Customer> customers = fileManager.loadCustomers(CUSTOMERS_FILE);
        customerManager.setCustomerList(customers);

        // 3. Tải Nhân viên (Mới)
        List<NhanVien> employees = fileManager.loadNhanVien(EMPLOYEES_FILE);
        employeeManager.setDanhSachNV(employees);

        // 4. Tải Đơn hàng
        List<Order> orders = fileManager.loadAllOrders(ORDERS_FILE);

        // 5. Tải Chi tiết đơn hàng
        List<OrderItem> items = fileManager.loadAllOrderItems(ORDER_ITEMS_FILE);

        // 6. Liên kết dữ liệu
        for (OrderItem item : items) {
            if (item instanceof FileManager.OrderItemWithOrderId) {
                int orderId = ((FileManager.OrderItemWithOrderId) item).orderId;
                Order foundOrder = orders.stream().filter(o -> o.getId() == orderId).findFirst().orElse(null);
                if (foundOrder != null) {
                    foundOrder.addItem(item);
                }
            }
        }

        for (Order order : orders) {
            Customer foundCustomer = customerManager.findById(order.getCustomerId());
            if (foundCustomer != null) {
                foundCustomer.addOrder(order);
            }
        }

        System.out.println(">> Đã tải " + products.size() + " SP, " + customers.size() + " KH, " + orders.size() + " ĐH, " + employees.size() + " NV.");
    }

    // (Mới) Thêm dữ liệu mẫu từ MenuMoHinh.java
    private static void initDefaultProducts() {
        System.out.println(">> Không tìm thấy file products.txt. Đang khởi tạo dữ liệu mẫu...");
        productManager.addProduct(new AnimeModel("One Piece - Vua Hải Tặc", 120000, 10, "One Piece", "N/A"));
        productManager.addProduct(new AnimeModel("Naruto Bộ 6 nhân vật", 250000, 5, "Naruto", "N/A"));
        productManager.addProduct(new AnimeModel("Mô hình Luffy Gear 5", 800000, 7, "One Piece", "Luffy"));
        productManager.addProduct(new HeroModel("Mô hình Batman 1/10", 950000, 4, "Batman", "DC"));
        productManager.addProduct(new ScaleModel("Mô hình xe Ferrari 488", 980000, 3, "1:18", "Ferrari"));
        productManager.addProduct(new HeroModel("Lego Người Nhện", 600000, 4, "Spider-Man", "Marvel"));
        productManager.addProduct(new ScaleModel("Mô hình máy bay", 500000, 3, "1:200", "Boeing"));
        productManager.addProduct(new AnimeModel("Mô hình Gundam EXTRA", 337000, 1, "Gundam", "N/A"));
        productManager.addProduct(new AnimeModel("Mô hình Blind box", 245000, 4, "N/A", "N/A"));
        productManager.addProduct(new ScaleModel("Mô hình xe điều khiển", 980000, 2, "1:12", "N/A"));
    }

    private static void saveData() {
        fileManager.saveProducts(PRODUCTS_FILE, productManager.getProductList());
        fileManager.saveCustomers(CUSTOMERS_FILE, customerManager.getCustomerList());
        fileManager.saveNhanVien(EMPLOYEES_FILE, employeeManager.getDanhSachNV()); // Thêm

        List<Order> allOrders = new ArrayList<>();
        for (Customer c : customerManager.getCustomerList()) {
            allOrders.addAll(c.getOrderHistory());
        }
        fileManager.saveAllOrders(ORDERS_FILE, ORDER_ITEMS_FILE, allOrders);

        System.out.println(">> Đã lưu dữ liệu vào 5 file.");
    }
}