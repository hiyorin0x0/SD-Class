import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Lớp biểu diễn thông tin đơn hàng cần xử lý.
 */
public class Order {

    public enum PaymentMethod {
        COD("Thanh toán khi nhận hàng (COD)"),
        CREDIT_CARD("Thẻ tín dụng / Ghi nợ quốc tế"),
        E_WALLET("Ví điện tử (MoMo / VNPay)"),
        POS_AT_STORE("Thanh toán tại quầy cửa hàng (POS)");

        private final String displayName;

        PaymentMethod(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    public enum OrderStatus {
        NEW,
        VALIDATED,
        PAID,
        COMPLETED,
        FAILED
    }

    private final String orderId;
    private final String customerName;
    private final String customerEmail;
    private final PaymentMethod paymentMethod;
    private final List<OrderItem> items;

    private String shippingAddress;
    private String pickupStoreCode;
    private OrderStatus status;

    private double subtotal;
    private double shippingFee;
    private double discountAmount;
    private double finalAmount;
    private String fulfillmentReference;

    public Order(String orderId, String customerName, String customerEmail, PaymentMethod paymentMethod) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.paymentMethod = paymentMethod;
        this.items = new ArrayList<>();
        this.status = OrderStatus.NEW;
    }

    public void addItem(OrderItem item) {
        this.items.add(item);
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public String getPickupStoreCode() {
        return pickupStoreCode;
    }

    public void setPickupStoreCode(String pickupStoreCode) {
        this.pickupStoreCode = pickupStoreCode;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getShippingFee() {
        return shippingFee;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setPricingSummary(double subtotal, double shippingFee, double discountAmount, double finalAmount) {
        this.subtotal = subtotal;
        this.shippingFee = shippingFee;
        this.discountAmount = discountAmount;
        this.finalAmount = finalAmount;
    }

    public String getFulfillmentReference() {
        return fulfillmentReference;
    }

    public void setFulfillmentReference(String fulfillmentReference) {
        this.fulfillmentReference = fulfillmentReference;
    }

    public double getTotalWeightKg() {
        double total = 0.0;
        for (OrderItem item : items) {
            total += item.getTotalWeightKg();
        }
        return total;
    }
}
