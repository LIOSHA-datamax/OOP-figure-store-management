package account;

public interface ICustomerManageable {
    Customer register(String username, String password, String fullName, String phone, String address);
    Customer login(String username, String password);
    Customer findByUsername(String username);
    Customer findById(int id);
}
