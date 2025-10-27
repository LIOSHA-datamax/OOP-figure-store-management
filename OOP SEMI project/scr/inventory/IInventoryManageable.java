package inventory;

import product.Product;
import java.util.List;
import java.util.Scanner;

public interface IInventoryManageable {
    void addProduct(Product product);
    boolean updateProduct(int id, Scanner scanner);
    boolean deleteProduct(int id);
    Product findProductById(int id);
    List<Product> findProductByName(String name);
    void showAllProducts();
}
