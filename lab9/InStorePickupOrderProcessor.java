/**
 * ConcreteClass 3: Xử lý đơn hàng đặt trước và nhận trực tiếp tại cửa hàng (Click & Collect).
 * Triển khai quy trình kiểm tra chi nhánh, miễn phí giao vận và ưu đãi nhận tại quầy.
 */
public class InStorePickupOrderProcessor extends OrderProcessor {

    private static final double PICKUP_SUBSIDY_THRESHOLD = 500_000.0;
    private static final double PICKUP_SUBSIDY_AMOUNT = 30_000.0;

    @Override
    protected String getOrderTypeName() {
        return "ĐƠN HÀNG NHẬN TẠI CỬA HÀNG (CLICK & COLLECT)";
    }

    @Override
    protected boolean validateSpecificOrder(Order order) {
        String storeCode = order.getPickupStoreCode();
        if (storeCode == null || storeCode.trim().isEmpty()) {
            System.out.println("  [Bước 2 - Thay đổi]   Lỗi: Chưa chọn mã chi nhánh cửa hàng nhận hàng.");
            return false;
        }
        System.out.println("  [Bước 2 - Thay đổi]   Chi nhánh \"" + storeCode + "\" xác nhận còn đủ tồn kho tại quầy.");
        return true;
    }

    @Override
    protected double calculateShippingFee(Order order, double subtotal) {
        return 0.0; // Khách hàng tự đến nhận tại cửa hàng nên miễn phí vận chuyển
    }

    @Override
    protected double calculateSpecialDiscount(Order order, double subtotal) {
        // Ghi đè Hook Method: Trợ giá 30,000 VNĐ cho đơn từ 500,000 VNĐ khi khách tự đến cửa hàng nhận
        if (subtotal >= PICKUP_SUBSIDY_THRESHOLD) {
            return PICKUP_SUBSIDY_AMOUNT;
        }
        return 0.0;
    }

    @Override
    protected boolean processPayment(Order order, double finalAmount) {
        Order.PaymentMethod method = order.getPaymentMethod();
        if (method == Order.PaymentMethod.COD) {
            System.out.println("  [Bước 5 - Thay đổi]   Lỗi: Đơn nhận tại cửa hàng không dùng COD của đơn vị giao vận.");
            return false;
        }
        System.out.println("  [Bước 5 - Thay đổi]   Xác nhận thanh toán "
                + formatCurrency(finalAmount) + " bằng hình thức: " + method.getDisplayName() + ".");
        return true;
    }

    @Override
    protected String deliverOrder(Order order) {
        String pickupQr = "QR-PICKUP-" + order.getPickupStoreCode() + "-" + order.getOrderId();
        System.out.println("  [Bước 6 - Thay đổi]   Niêm phong giữ hàng tại quầy "
                + order.getPickupStoreCode() + " | Mã QR nhận hàng: " + pickupQr);
        return pickupQr;
    }

    @Override
    protected void afterOrderCompleted(Order order) {
        System.out.println("  [Hậu xử lý - Hook]    Gửi SMS hướng dẫn vị trí quầy dịch vụ & thời hạn giữ hàng 48 giờ.");
    }
}
