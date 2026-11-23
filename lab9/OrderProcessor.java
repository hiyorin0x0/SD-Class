import java.util.Locale;

/**
 * AbstractClass trong mẫu thiết kế Template Method.
 * Định nghĩa khung thuật toán (skeleton) cho quy trình xử lý đơn hàng đa kênh.
 */
public abstract class OrderProcessor {

    /**
     * TEMPLATE METHOD: Cố định trình tự các bước xử lý đơn hàng.
     * Từ khóa 'final' đảm bảo các lớp con không thể thay đổi cấu trúc khung thuật toán.
     *
     * @param order Đơn hàng cần xử lý
     * @return true nếu xử lý thành công, false nếu đơn hàng bị từ chối
     */
    public final boolean processOrder(Order order) {
        printBanner(order);

        // Bước 1 [Cố định]: Kiểm tra thông tin chung của đơn hàng & tính tạm tính
        if (!validateCommonInfo(order)) {
            handleOrderFailure(order, "Thông tin cơ bản của đơn hàng không hợp lệ.");
            return false;
        }
        double subtotal = calculateSubtotal(order);
        System.out.println("  [Bước 1 - Chung]      Kiểm tra thông tin hợp lệ | Tạm tính: " + formatCurrency(subtotal));

        // Bước 2 [Thay đổi - Abstract]: Kiểm tra điều kiện đặc thù của từng kênh đơn hàng
        if (!validateSpecificOrder(order)) {
            handleOrderFailure(order, "Không đáp ứng điều kiện đặc thù của loại đơn hàng.");
            return false;
        }
        order.setStatus(Order.OrderStatus.VALIDATED);

        // Bước 3 [Thay đổi - Abstract]: Tính phí vận chuyển tùy theo hình thức giao nhận
        double shippingFee = calculateShippingFee(order, subtotal);
        System.out.println("  [Bước 3 - Thay đổi]   Phí vận chuyển áp dụng: " + formatCurrency(shippingFee));

        // Bước 4 [Tùy chọn - Hook]: Áp dụng chiết khấu đặc thù nếu lớp con ghi đè
        double discount = calculateSpecialDiscount(order, subtotal);
        if (discount > 0) {
            System.out.println("  [Bước 4 - Hook]       Ưu đãi chiết khấu đặc thù: -" + formatCurrency(discount));
        } else {
            System.out.println("  [Bước 4 - Hook]       Không có chiết khấu đặc thù (mặc định: 0 VNĐ)");
        }

        double finalAmount = Math.max(0.0, subtotal + shippingFee - discount);
        order.setPricingSummary(subtotal, shippingFee, discount, finalAmount);

        // Bước 5 [Thay đổi - Abstract]: Thực hiện thanh toán theo quy tắc riêng
        if (!processPayment(order, finalAmount)) {
            handleOrderFailure(order, "Thanh toán thất bại hoặc phương thức không được hỗ trợ.");
            return false;
        }
        order.setStatus(Order.OrderStatus.PAID);

        // Bước 6 [Thay đổi - Abstract]: Đóng gói / Cấp phát và bàn giao đơn hàng
        String fulfillmentRef = deliverOrder(order);
        order.setFulfillmentReference(fulfillmentRef);

        // Bước 7 [Cố định]: Xuất hóa đơn chuẩn hóa và gửi thông báo xác nhận
        order.setStatus(Order.OrderStatus.COMPLETED);
        generateInvoiceAndNotify(order);

        // Bước mở rộng [Tùy chọn - Hook]: Hậu xử lý sau khi hoàn tất đơn hàng
        afterOrderCompleted(order);

        System.out.println("========================================================================\n");
        return true;
    }

    // ==================== CÁC BƯỚC CỐ ĐỊNH (CONCRETE OPERATIONS) ====================

    private void printBanner(Order order) {
        String id = (order != null) ? order.getOrderId() : "N/A";
        System.out.println("========================================================================");
        System.out.println("XỬ LÝ ĐƠN HÀNG #" + id + " | LOẠI: " + getOrderTypeName());
        System.out.println("------------------------------------------------------------------------");
    }

    private boolean validateCommonInfo(Order order) {
        if (order == null || order.getOrderId() == null || order.getOrderId().trim().isEmpty()) {
            return false;
        }
        if (order.getCustomerName() == null || order.getCustomerName().trim().isEmpty()) {
            return false;
        }
        if (order.getItems().isEmpty()) {
            return false;
        }
        for (OrderItem item : order.getItems()) {
            if (item.getQuantity() <= 0 || item.getUnitPrice() < 0) {
                return false;
            }
        }
        return true;
    }

    private double calculateSubtotal(Order order) {
        double sum = 0.0;
        for (OrderItem item : order.getItems()) {
            sum += item.getLineTotal();
        }
        return sum;
    }

    private void generateInvoiceAndNotify(Order order) {
        System.out.println("  [Bước 7 - Chung]      Xuất hóa đơn & Gửi thông báo hoàn tất:");
        System.out.println("     + Khách hàng       : " + order.getCustomerName() + " (" + order.getCustomerEmail() + ")");
        System.out.println("     + Tổng tiền hàng   : " + formatCurrency(order.getSubtotal()));
        System.out.println("     + Phí vận chuyển   : " + formatCurrency(order.getShippingFee()));
        System.out.println("     + Giảm giá ưu đãi  : -" + formatCurrency(order.getDiscountAmount()));
        System.out.println("     + TỔNG THANH TOÁN  : " + formatCurrency(order.getFinalAmount()));
        System.out.println("     + Mã giao nhận/Key : " + order.getFulfillmentReference());
        System.out.println("     + Trạng thái       : " + order.getStatus());
    }

    private void handleOrderFailure(Order order, String reason) {
        if (order != null) {
            order.setStatus(Order.OrderStatus.FAILED);
        }
        System.out.println("  [TỪ CHỐI ĐƠN HÀNG]    Lý do: " + reason);
        System.out.println("========================================================================\n");
    }

    protected final String formatCurrency(double amount) {
        return String.format(Locale.US, "%,.0f VNĐ", amount);
    }

    // ==================== CÁC BƯỚC THAY ĐỔI BẮT BUỘC (ABSTRACT METHODS) ====================

    protected abstract String getOrderTypeName();

    protected abstract boolean validateSpecificOrder(Order order);

    protected abstract double calculateShippingFee(Order order, double subtotal);

    protected abstract boolean processPayment(Order order, double finalAmount);

    protected abstract String deliverOrder(Order order);

    // ==================== CÁC PHƯƠNG THỨC MÓC NỐI TÙY CHỌN (HOOK METHODS) ====================

    /**
     * Hook Method: Mặc định không áp dụng chiết khấu đặc thù (trả về 0).
     * Các lớp con có thể tùy chọn ghi đè để bổ sung chính sách ưu đãi riêng.
     */
    protected double calculateSpecialDiscount(Order order, double subtotal) {
        return 0.0;
    }

    /**
     * Hook Method: Mặc định không thực hiện thêm tác vụ hậu xử lý.
     * Các lớp con có thể ghi đè để gửi thêm hướng dẫn sử dụng, bản đồ cửa hàng, v.v.
     */
    protected void afterOrderCompleted(Order order) {
        // Mặc định để trống
    }
}
