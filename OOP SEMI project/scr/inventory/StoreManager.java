package inventory;

import product.Product;
import product.ScaleModel;
import product.PaintTool;
import product.AnimeModel; // Thêm import
import product.HeroModel;  // Thêm import
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StoreManager implements IInventoryManageable {

    private List<Product> productList;

    public StoreManager() {
        this.productList = new ArrayList<>();
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }

    @Override
    public void addProduct(Product product) {
        productList.add(product);
        System.out.println(">> Đã thêm sản phẩm thành công!");
    }

    @Override
    public boolean updateProduct(int id, Scanner scanner) {
        Product product = findProductById(id);
        if (product == null) {
            System.out.println(">> Lỗi: Không tìm thấy sản phẩm với ID: " + id);
            return false;
        }

        System.out.println("Đang cập nhật cho sản phẩm:");
        product.showDetails();

        try {
            System.out.print("Nhập tên mới (bỏ trống để giữ cũ '" + product.getName() + "'): ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) {
                product.setName(name);
            }

            System.out.print("Nhập giá mới (bỏ trống để giữ cũ '" + product.getPrice() + "'): ");
            String priceStr = scanner.nextLine();
            if (!priceStr.isEmpty()) {
                product.setPrice(Double.parseDouble(priceStr));
            }

            System.out.print("Nhập số lượng mới (bỏ trống để giữ cũ '" + product.getQuantity() + "'): ");
            String quantityStr = scanner.nextLine();
            if (!quantityStr.isEmpty()) {
                product.setQuantity(Integer.parseInt(quantityStr));
            }

            if (product instanceof ScaleModel) {
                ScaleModel model = (ScaleModel) product;
                System.out.print("Nhập tỷ lệ mới (bỏ trống để giữ cũ '" + model.getScale() + "'): ");
                String scale = scanner.nextLine();
                if (!scale.isEmpty()) model.setScale(scale);

            } else if (product instanceof PaintTool) {
                PaintTool tool = (PaintTool) product;
                System.out.print("Nhập màu mới (bỏ trống để giữ cũ '" + tool.getColor() + "'): ");
                String color = scanner.nextLine();
                if (!color.isEmpty()) tool.setColor(color);
            } else if (product instanceof AnimeModel) { // Cập nhật logic
                AnimeModel model = (AnimeModel) product;
                System.out.print("Nhập tên nhân vật mới (bỏ trống để giữ cũ '" + model.getCharacterName() + "'): ");
                String character = scanner.nextLine();
                if (!character.isEmpty()) model.setCharacterName(character);
            } else if (product instanceof HeroModel) { // Cập nhật logic
                HeroModel model = (HeroModel) product;
                System.out.print("Nhập tên vũ trụ mới (bỏ trống để giữ cũ '" + model.getUniverse() + "'): ");
                String universe = scanner.nextLine();
                if (!universe.isEmpty()) model.setUniverse(universe);
            }

            System.out.println(">> Cập nhật thành công!");
            return true;
        } catch (NumberFormatException e) {
            System.out.println(">> Lỗi: Nhập sai định dạng số.");
            return false;
        }
    }

    @Override
    public boolean deleteProduct(int id) {
        Product product = findProductById(id);
        if (product != null) {
            productList.remove(product);
            System.out.println(">> Đã xóa sản phẩm thành công!");
            return true;
        }
        System.out.println(">> Lỗi: Không tìm thấy sản phẩm để xóa.");
        return false;
    }

    @Override
    public Product findProductById(int id) {
        for (Product product : productList) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    @Override
    public List<Product> findProductByName(String name) {
        List<Product> foundList = new ArrayList<>();
        for (Product product : productList) {
            if (product.getName().toLowerCase().contains(name.toLowerCase())) {
                foundList.add(product);
            }
        }
        return foundList;
    }

    @Override
    public void showAllProducts() {
        if (productList.isEmpty()) {
            System.out.println(">> Kho hàng trống.");
            return;
        }
        System.out.println("\n--- DANH SÁCH TẤT CẢ SẢN PHẨM ---");
        for (Product product : productList) {
            product.showDetails();
        }
        System.out.println("------------------------------------");
    }
}