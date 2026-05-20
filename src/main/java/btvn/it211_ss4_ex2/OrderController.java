package btvn.it211_ss4_ex2;

import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {

    static class Order {
        private String orderId;
        private String customerName;
        private String address;
        private String productId;
        private int quantity;

        // Constructor mặc định (cần thiết cho Jackson để deserialize JSON từ request body)
        public Order() {}

        // Getters và Setters bắt buộc phải có
        public String getOrderId() { return orderId; }
        public void setOrderId(String orderId) { this.orderId = orderId; }

        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }

        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }

        public String getProductId() { return productId; }
        public void setProductId(String productId) { this.productId = productId; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }

    /**
     * Endpoint tạo đơn hàng mới
     * Method: POST
     * URI: /api/v1/orders
     */
    @PostMapping("/orders")
    public Order createOrder(@RequestBody Order newOrder) {
        // 1. Hệ thống tự động sinh orderId duy nhất bằng UUID
        String generatedOrderId = UUID.randomUUID().toString();
        newOrder.setOrderId(generatedOrderId);

        // 2. (Mô phỏng) Lưu vào database ở bước này
        // orderRepository.save(newOrder);

        // 3. Trả về đối tượng Order hoàn chỉnh đã kèm orderId cho Client
        return newOrder;
    }
}
