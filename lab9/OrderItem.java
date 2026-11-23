/**
 * Lớp biểu diễn một mặt hàng trong đơn hàng.
 */
public class OrderItem {
    private final String productId;
    private final String productName;
    private final int quantity;
    private final double unitPrice;
    private final double weightKg;

    public OrderItem(String productId, String productName, int quantity, double unitPrice, double weightKg) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.weightKg = weightKg;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public double getLineTotal() {
        return quantity * unitPrice;
    }

    public double getTotalWeightKg() {
        return quantity * weightKg;
    }
}
