/**
 * ConcreteClass 2: Xử lý đơn hàng sản phẩm số (Khóa học trực tuyến, E-book, Bản quyền phần mềm).
 * Triển khai các bước trừu tượng và ghi đè cả 2 Hook Method để áp dụng ưu đãi số & gửi hướng dẫn kích hoạt.
 */
public class DigitalProductOrderProcessor extends OrderProcessor {

    private static final double DIGITAL_DISCOUNT_RATE = 0.05; // Giảm 5% khuyến khích sản phẩm số

    @Override
    protected String getOrderTypeName() {
        return "ĐƠN HÀNG SẢN PHẨM SỐ (LICENSE / E-BOOK)";
    }

    @Override
    protected boolean validateSpecificOrder(Order order) {
        String email = order.getCustomerEmail();
        if (email == null || !email.contains("@") || !email.contains(".")) {
            System.out.println("  [Bước 2 - Thay đổi]   Lỗi: Email nhận bản quyền không hợp lệ.");
            return false;
        }
        System.out.println("  [Bước 2 - Thay đổi]   Email nhận bản quyền hợp lệ (" + email + ") | Máy chủ License sẵn sàng.");
        return true;
    }

    @Override
    protected double calculateShippingFee(Order order, double subtotal) {
        return 0.0; // Sản phẩm số giao qua Internet nên không phát sinh phí vận chuyển
    }

    @Override
    protected double calculateSpecialDiscount(Order order, double subtotal) {
        // Ghi đè Hook Method: Giảm 5% cho đơn hàng sản phẩm số không tốn chi phí kho bãi/in ấn
        return subtotal * DIGITAL_DISCOUNT_RATE;
    }

    @Override
    protected boolean processPayment(Order order, double finalAmount) {
        Order.PaymentMethod method = order.getPaymentMethod();
        // Sản phẩm số bắt buộc thanh toán trực tuyến tức thời (không hỗ trợ COD hoặc POS)
        if (method != Order.PaymentMethod.CREDIT_CARD && method != Order.PaymentMethod.E_WALLET) {
            System.out.println("  [Bước 5 - Thay đổi]   Lỗi: Sản phẩm số bắt buộc thanh toán trực tuyến (Thẻ/Ví điện tử), không hỗ trợ "
                    + method.getDisplayName() + ".");
            return false;
        }
        System.out.println("  [Bước 5 - Thay đổi]   Thanh toán trực tuyến thành công "
                + formatCurrency(finalAmount) + " qua " + method.getDisplayName() + ".");
        return true;
    }

    @Override
    protected String deliverOrder(Order order) {
        String licenseKey = "LIC-" + order.getOrderId() + "-2026-PRO";
        System.out.println("  [Bước 6 - Thay đổi]   Kích hoạt khóa bản quyền & gửi link tải qua Email | Key: " + licenseKey);
        return licenseKey;
    }

    @Override
    protected void afterOrderCompleted(Order order) {
        // Ghi đè Hook Method hậu xử lý
        System.out.println("  [Hậu xử lý - Hook]    Đã gửi kèm tài liệu hướng dẫn cài đặt & kích hoạt bản quyền tới "
                + order.getCustomerEmail() + ".");
    }
}
