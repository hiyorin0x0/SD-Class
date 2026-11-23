/**
 * ConcreteClass 1: Xử lý đơn hàng vật lý giao tận nơi qua đơn vị vận chuyển.
 * Sử dụng nguyên bản các Hook mặc định của lớp cha và triển khai các bước trừu tượng.
 */
public class PhysicalDeliveryOrderProcessor extends OrderProcessor {

    private static final double FREE_SHIPPING_THRESHOLD = 2_000_000.0;
    private static final double BASE_SHIPPING_FEE = 30_000.0;
    private static final double EXTRA_WEIGHT_FEE_PER_KG = 10_000.0;

    @Override
    protected String getOrderTypeName() {
        return "ĐƠN HÀNG VẬT LÝ - GIAO TẬN NƠI";
    }

    @Override
    protected boolean validateSpecificOrder(Order order) {
        if (order.getShippingAddress() == null || order.getShippingAddress().trim().isEmpty()) {
            System.out.println("  [Bước 2 - Thay đổi]   Lỗi: Thiếu địa chỉ giao hàng vật lý.");
            return false;
        }
        if (order.getTotalWeightKg() <= 0) {
            System.out.println("  [Bước 2 - Thay đổi]   Lỗi: Trọng lượng kiện hàng vật lý phải lớn hơn 0 kg.");
            return false;
        }
        System.out.println("  [Bước 2 - Thay đổi]   Xác nhận địa chỉ giao: \"" + order.getShippingAddress()
                + "\" | Tổng khối lượng: " + order.getTotalWeightKg() + " kg");
        return true;
    }

    @Override
    protected double calculateShippingFee(Order order, double subtotal) {
        if (subtotal >= FREE_SHIPPING_THRESHOLD) {
            return 0.0; // Miễn phí vận chuyển cho đơn từ 2,000,000 VNĐ
        }
        double extraKg = Math.max(0.0, Math.ceil(order.getTotalWeightKg() - 1.0));
        return BASE_SHIPPING_FEE + (extraKg * EXTRA_WEIGHT_FEE_PER_KG);
    }

    @Override
    protected boolean processPayment(Order order, double finalAmount) {
        Order.PaymentMethod method = order.getPaymentMethod();
        if (method == Order.PaymentMethod.POS_AT_STORE) {
            System.out.println("  [Bước 5 - Thay đổi]   Lỗi: Đơn giao tận nơi không hỗ trợ thanh toán POS tại quầy.");
            return false;
        }
        if (method == Order.PaymentMethod.COD) {
            System.out.println("  [Bước 5 - Thay đổi]   Đăng ký thu hộ COD số tiền "
                    + formatCurrency(finalAmount) + " khi bưu tá giao hàng.");
        } else {
            System.out.println("  [Bước 5 - Thay đổi]   Đã khấu trừ trực tuyến "
                    + formatCurrency(finalAmount) + " qua " + method.getDisplayName() + ".");
        }
        return true;
    }

    @Override
    protected String deliverOrder(Order order) {
        String trackingCode = "VNPOST-" + order.getOrderId() + "-VN";
        System.out.println("  [Bước 6 - Thay đổi]   Đóng gói chống sốc, bàn giao bưu cục | Mã vận đơn: " + trackingCode);
        return trackingCode;
    }
}
