package product;

public class PaintTool extends Product {
    private String toolType;
    private String color;

    public PaintTool(String name, double price, int quantity, String toolType, String color) {
        super(name, price, quantity);
        this.toolType = toolType;
        this.color = (color == null || color.isEmpty()) ? "N/A" : color;
    }

    public PaintTool(int id, String name, double price, int quantity, String toolType, String color) {
        super(id, name, price, quantity);
        this.toolType = toolType;
        this.color = color;
    }

    @Override
    public void showDetails() {
        System.out.printf("[DỤNG CỤ] ID: %-3d | Tên: %-20s | Loại: %-10s | Màu: %-10s | Giá: %,10.0f VND | SL: %d%n",
                id, name, toolType, color, price, quantity);
    }

    @Override
    public String toFileString() {
        return String.format("TOOL,%d,%s,%.0f,%d,%s,%s",
                id, name, price, quantity, toolType, color);
    }

    public String getToolType() { return toolType; }
    public void setToolType(String toolType) { this.toolType = toolType; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
}
