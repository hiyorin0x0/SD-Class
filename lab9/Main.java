import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Chương trình minh họa và kiểm thử mẫu thiết kế Template Method
 * cho bài toán Hệ thống Xử lý Đơn hàng Đa kênh (Omnichannel Order Processing).
 */
public class Main {

    public static void main(String[] args) {
        // Đảm bảo hiển thị tiếng Việt chuẩn UTF-8 trên mọi môi trường Console/Terminal
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        System.out.println("************************************************************************");
        System.out.println("*     MINH HỌA MẪU THIẾT KẾ TEMPLATE METHOD - XỬ LÝ ĐƠN HÀNG JAVA     *");
        System.out.println("************************************************************************\n");

        // Khởi tạo các bộ xử lý đơn hàng cụ thể thông qua kiểu tham chiếu lớp trừu tượng
        OrderProcessor physicalProcessor = new PhysicalDeliveryOrderProcessor();
        OrderProcessor digitalProcessor = new DigitalProductOrderProcessor();
        OrderProcessor pickupProcessor = new InStorePickupOrderProcessor();

        // ----------------------------------------------------------------------
        // TRƯỜNG HỢP 1: Đơn hàng vật lý giao tận nơi (thanh toán COD)
        // ----------------------------------------------------------------------
        Order order1 = new Order("ORD-1001", "Nguyễn Văn An", "an.nguyen@gmail.com", Order.PaymentMethod.COD);
        order1.setShippingAddress("125 Nguyễn Trãi, Quận Thanh Xuân, Hà Nội");
        order1.addItem(new OrderItem("SP-01", "Bàn phím cơ không dây Keychron", 1, 1_200_000, 1.2));
        order1.addItem(new OrderItem("SP-02", "Chuột công thái học Logitech", 1, 350_000, 0.3));
        physicalProcessor.processOrder(order1);

        // ----------------------------------------------------------------------
        // TRƯỜNG HỢP 2: Đơn hàng sản phẩm số (Ví điện tử, áp dụng cả 2 Hook)
        // ----------------------------------------------------------------------
        Order order2 = new Order("ORD-1002", "Trần Thị Minh Châu", "chau.tran@edu.vn", Order.PaymentMethod.E_WALLET);
        order2.addItem(new OrderItem("DG-01", "Khóa học Design Patterns thực chiến với Java", 1, 800_000, 0.0));
        order2.addItem(new OrderItem("DG-02", "Bản quyền phần mềm IntelliJ IDEA (1 năm)", 1, 1_200_000, 0.0));
        digitalProcessor.processOrder(order2);

        // ----------------------------------------------------------------------
        // TRƯỜNG HỢP 3: Đơn hàng nhận trực tiếp tại cửa hàng (Click & Collect)
        // ----------------------------------------------------------------------
        Order order3 = new Order("ORD-1003", "Lê Hoàng Nam", "nam.le@company.vn", Order.PaymentMethod.POS_AT_STORE);
        order3.setPickupStoreCode("STORE-HCM-Q1");
        order3.addItem(new OrderItem("SP-05", "Tai nghe chống ồn Sony WH-CH720N", 1, 950_000, 0.4));
        pickupProcessor.processOrder(order3);

        // ----------------------------------------------------------------------
        // TRƯỜNG HỢP 4: Đơn hàng không hợp lệ (Mua sản phẩm số nhưng chọn COD)
        // ----------------------------------------------------------------------
        Order order4 = new Order("ORD-1004", "Phạm Quốc Bảo", "bao.pham@gmail.com", Order.PaymentMethod.COD);
        order4.addItem(new OrderItem("DG-09", "E-book Clean Architecture (PDF/EPUB)", 1, 250_000, 0.0));
        digitalProcessor.processOrder(order4);

        // ----------------------------------------------------------------------
        // CHẠY BỘ KIỂM THỬ TỰ ĐỘNG (AUTOMATED VERIFICATION TESTS)
        // ----------------------------------------------------------------------
        runAutomatedTests(order1, order2, order3, order4);
    }

    private static void runAutomatedTests(Order order1, Order order2, Order order3, Order order4) {
        System.out.println("************************************************************************");
        System.out.println("*                  KẾT QUẢ KIỂM THỬ TỰ ĐỘNG (UNIT TESTS)               *");
        System.out.println("************************************************************************");

        int passed = 0;
        int total = 5;

        // Test 1: Kiểm tra tính phí vận chuyển và tổng thanh toán đơn vật lý (1.5kg -> 40,000đ ship)
        boolean test1 = order1.getStatus() == Order.OrderStatus.COMPLETED
                && Math.abs(order1.getSubtotal() - 1_550_000) < 0.01
                && Math.abs(order1.getShippingFee() - 40_000) < 0.01
                && Math.abs(order1.getDiscountAmount() - 0) < 0.01
                && Math.abs(order1.getFinalAmount() - 1_590_000) < 0.01
                && "VNPOST-ORD-1001-VN".equals(order1.getFulfillmentReference());
        passed += reportTest("TC01 - Đơn vật lý (tính phí ship theo khối lượng & Hook mặc định)", test1);

        // Test 2: Kiểm tra đơn sản phẩm số (miễn phí ship + Hook giảm 5% = 100,000đ)
        boolean test2 = order2.getStatus() == Order.OrderStatus.COMPLETED
                && Math.abs(order2.getSubtotal() - 2_000_000) < 0.01
                && Math.abs(order2.getShippingFee() - 0) < 0.01
                && Math.abs(order2.getDiscountAmount() - 100_000) < 0.01
                && Math.abs(order2.getFinalAmount() - 1_900_000) < 0.01
                && "LIC-ORD-1002-2026-PRO".equals(order2.getFulfillmentReference());
        passed += reportTest("TC02 - Đơn sản phẩm số (0đ ship, Hook giảm 5% & cấp License Key)", test2);

        // Test 3: Kiểm tra đơn nhận tại cửa hàng (0đ ship + Hook trợ giá 30,000đ)
        boolean test3 = order3.getStatus() == Order.OrderStatus.COMPLETED
                && Math.abs(order3.getSubtotal() - 950_000) < 0.01
                && Math.abs(order3.getShippingFee() - 0) < 0.01
                && Math.abs(order3.getDiscountAmount() - 30_000) < 0.01
                && Math.abs(order3.getFinalAmount() - 920_000) < 0.01
                && "QR-PICKUP-STORE-HCM-Q1-ORD-1003".equals(order3.getFulfillmentReference());
        passed += reportTest("TC03 - Đơn nhận tại quầy (0đ ship, Hook giảm 30k & sinh mã QR)", test3);

        // Test 4: Kiểm tra chặn đơn sản phẩm số chọn thanh toán COD không hợp lệ
        boolean test4 = order4.getStatus() == Order.OrderStatus.FAILED
                && order4.getFulfillmentReference() == null;
        passed += reportTest("TC04 - Từ chối đơn sản phẩm số dùng COD (dừng trước bước cấp Key)", test4);

        // Test 5: Kiểm tra chính sách miễn phí vận chuyển đơn vật lý từ 2,000,000 VNĐ
        Order freeShipOrder = new Order("ORD-1005", "Hoàng Hải", "hai@mail.com", Order.PaymentMethod.CREDIT_CARD);
        freeShipOrder.setShippingAddress("01 Đại Cồ Việt, Hai Bà Trưng, Hà Nội");
        freeShipOrder.addItem(new OrderItem("SP-99", "Màn hình đồ họa 27 inch 4K", 1, 6_500_000, 5.2));
        // Ẩn log tạm thời khi chạy kiểm thử biên TC05 để bảng kết quả gọn gàng
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(PrintStream.nullOutputStream(), true, StandardCharsets.UTF_8));
        boolean ok = new PhysicalDeliveryOrderProcessor().processOrder(freeShipOrder);
        System.setOut(originalOut);

        boolean test5 = ok
                && freeShipOrder.getStatus() == Order.OrderStatus.COMPLETED
                && Math.abs(freeShipOrder.getShippingFee() - 0) < 0.01
                && Math.abs(freeShipOrder.getFinalAmount() - 6_500_000) < 0.01;
        passed += reportTest("TC05 - Miễn phí vận chuyển cho đơn vật lý đạt ngưỡng >= 2,000,000đ", test5);

        System.out.println("------------------------------------------------------------------------");
        System.out.printf("TỔNG KẾT KIỂM THỬ: Đạt %d/%d kịch bản (%s)%n",
                passed, total, (passed == total ? "100% THÀNH CÔNG" : "CÓ LỖI"));
        System.out.println("************************************************************************");
    }

    private static int reportTest(String testName, boolean passed) {
        System.out.printf("  [%s] %s%n", passed ? "PASS" : "FAIL", testName);
        return passed ? 1 : 0;
    }
}
