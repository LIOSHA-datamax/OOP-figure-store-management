package account;

import java.util.ArrayList;
import java.util.List;

public class CustomerManager implements ICustomerManageable {
    private List<Customer> customerList;

    public CustomerManager() {
        this.customerList = new ArrayList<>();
    }

    public List<Customer> getCustomerList() {
        return customerList;
    }

    public void setCustomerList(List<Customer> customerList) {
        this.customerList = customerList;
    }

    @Override
    public Customer register(String username, String password, String fullName, String phone, String address) {
        if (findByUsername(username) != null) {
            System.out.println(">> Lỗi: Tên đăng nhập đã tồn tại.");
            return null;
        }
        Customer newCustomer = new Customer(username, password, fullName, phone, address);
        customerList.add(newCustomer);
        System.out.println(">> Đăng ký thành công!");
        return newCustomer;
    }

    @Override
    public Customer login(String username, String password) {
        Customer customer = findByUsername(username);
        if (customer != null && customer.getPassword().equals(password)) {
            System.out.println(">> Đăng nhập thành công! Chào mừng " + customer.getUsername());
            return customer;
        }
        System.out.println(">> Lỗi: Sai tên đăng nhập hoặc mật khẩu.");
        return null;
    }

    @Override
    public Customer findByUsername(String username) {
        for (Customer customer : customerList) {
            if (customer.getUsername().equalsIgnoreCase(username)) {
                return customer;
            }
        }
        return null;
    }

    @Override
    public Customer findById(int id) {
        for (Customer customer : customerList) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }
}
