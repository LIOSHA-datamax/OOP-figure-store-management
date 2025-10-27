package product;

public class ScaleModel extends Product {
    private String scale;
    private String brand;

    public ScaleModel(String name, double price, int quantity, String scale, String brand) {
        super(name, price, quantity);
        this.scale = scale;
        this.brand = brand;
    }

    public ScaleModel(int id, String name, double price, int quantity, String scale, String brand) {
        super(id, name, price, quantity);
        this.scale = scale;
        this.brand = brand;
    }

    @Override
    public void showDetails() {
        System.out.printf("[MÔ HÌNH] ID: %-3d | Tên: %-20s | Hãng: %-10s | Tỷ lệ: %-7s | Giá: %,10.0f VND | SL: %d%n",
                id, name, brand, scale, price, quantity);
    }

    @Override
    public String toFileString() {
        return String.format("MODEL,%d,%s,%.0f,%d,%s,%s",
                id, name, price, quantity, scale, brand);
    }

    public String getScale() { return scale; }
    public void setScale(String scale) { this.scale = scale; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
}
