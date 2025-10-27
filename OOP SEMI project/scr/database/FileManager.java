package database;

import product.Product;
import product.ScaleModel;
import product.PaintTool;
import product.AnimeModel;
import product.HeroModel;
import account.Customer;
import order.Order;
import order.OrderItem;
import employee.NhanVien; // Thêm import

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    public void saveProducts(String filename, List<Product> productList) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Product product : productList) {
                bw.write(product.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Lỗi khi lưu file sản phẩm: " + e.getMessage());
        }
    }

    public List<Product> loadProducts(String filename) {
        List<Product> loadedList = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) return loadedList;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 1) continue;

                String type = parts[0];
                int id = Integer.parseInt(parts[1]);
                String name = parts[2];
                double price = Double.parseDouble(parts[3]);
                int quantity = Integer.parseInt(parts[4]);

                Product product = null;
                if (type.equals("MODEL") && parts.length == 7) {
                    product = new ScaleModel(id, name, price, quantity, parts[5], parts[6]);
                } else if (type.equals("TOOL") && parts.length == 7) {
                    product = new PaintTool(id, name, price, quantity, parts[5], parts[6]);
                } else if (type.equals("ANIME") && parts.length == 7) {
                    product = new AnimeModel(id, name, price, quantity, parts[5], parts[6]);
                } else if (type.equals("HERO") && parts.length == 7) {
                    product = new HeroModel(id, name, price, quantity, parts[5], parts[6]);
                }

                if (product != null) {
                    loadedList.add(product);
                    Product.updateNextId(id);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Lỗi khi đọc file sản phẩm: " + e.getMessage());
        }
        return loadedList;
    }

    public void saveCustomers(String filename, List<Customer> customerList) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Customer customer : customerList) {
                bw.write(customer.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Lỗi khi lưu file khách hàng: " + e.getMessage());
        }
    }

    public List<Customer> loadCustomers(String filename) {
        List<Customer> loadedList = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) return loadedList;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    int id = Integer.parseInt(parts[0]);
                    Customer customer = new Customer(id, parts[1], parts[2], parts[3], parts[4], parts[5]);
                    loadedList.add(customer);
                    Customer.updateNextId(id);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Lỗi khi đọc file khách hàng: " + e.getMessage());
        }
        return loadedList;
    }

    public void saveAllOrders(String orderFile, String itemFile, List<Order> orderList) {
        try (BufferedWriter orderBw = new BufferedWriter(new FileWriter(orderFile));
             BufferedWriter itemBw = new BufferedWriter(new FileWriter(itemFile))) {

            for (Order order : orderList) {
                orderBw.write(order.toFileString());
                orderBw.newLine();
                for (OrderItem item : order.getItems()) {
                    itemBw.write(item.toFileString(order.getId()));
                    itemBw.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi khi lưu file đơn hàng: " + e.getMessage());
        }
    }

    public List<Order> loadAllOrders(String filename) {
        List<Order> loadedList = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) return loadedList;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0]);
                    int customerId = Integer.parseInt(parts[1]);
                    LocalDate date = LocalDate.parse(parts[2]);
                    double totalPrice = Double.parseDouble(parts[3]);
                    String paymentMethod = parts[4];
                    Order order = new Order(id, customerId, date, totalPrice, paymentMethod);
                    loadedList.add(order);
                    Order.updateNextId(id);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Lỗi khi đọc file đơn hàng: " + e.getMessage());
        }
        return loadedList;
    }

    public List<OrderItem> loadAllOrderItems(String filename) {
        List<OrderItem> loadedList = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) return loadedList;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    int productId = Integer.parseInt(parts[1]);
                    String name = parts[2];
                    int quantity = Integer.parseInt(parts[3]);
                    double price = Double.parseDouble(parts[4]);
                    OrderItem item = new OrderItemWithOrderId(Integer.parseInt(parts[0]), productId, name, quantity, price);
                    loadedList.add(item);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Lỗi khi đọc file chi tiết đơn hàng: " + e.getMessage());
        }
        return loadedList;
    }

    public static class OrderItemWithOrderId extends OrderItem {
        public int orderId;
        public OrderItemWithOrderId(int orderId, int productId, String productName, int quantity, double unitPrice) {
            super(productId, productName, quantity, unitPrice);
            this.orderId = orderId;
        }
    }

    // --- Module NhanVien (Mới) ---
    public void saveNhanVien(String filename, List<NhanVien> list) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (NhanVien nv : list) {
                bw.write(nv.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Lỗi khi lưu file nhân viên: " + e.getMessage());
        }
    }

    public List<NhanVien> loadNhanVien(String filename) {
        List<NhanVien> loadedList = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) return loadedList;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    NhanVien nv = new NhanVien(
                            parts[0],
                            parts[1],
                            Integer.parseInt(parts[2]),
                            parts[3],
                            Double.parseDouble(parts[4]),
                            Double.parseDouble(parts[5])
                    );
                    loadedList.add(nv);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Lỗi khi đọc file nhân viên: " + e.getMessage());
        }
        return loadedList;
    }
}