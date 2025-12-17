package x10.trainup.commons.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import x10.trainup.commons.domain.enums.OrderStatus;
import x10.trainup.commons.domain.enums.PaymentMethod;
import x10.trainup.commons.domain.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderEntity {

    private String id;                          // ID đơn hàng
    private String orderNumber;                 // Mã đơn hàng (ORD-20250115-001)
    private String userId;                      // ID người đặt hàng
    private OrderStatus status;                 // PENDING, CONFIRMED, SHIPPING, DELIVERED, CANCELLED
    private PaymentStatus paymentStatus;        // UNPAID, PAID
    private PaymentMethod paymentMethod;        // COD, BANK_TRANSFER, MOMO
    private List<OrderItemEntity> items;        // Danh sách sản phẩm
    private BigDecimal subtotal;                // Tổng tiền hàng
    private BigDecimal shippingFee;             // Phí ship
    private BigDecimal totalAmount;             // Tổng tiền = subtotal + shippingFee
    private ShippingAddressEntity shippingAddress;            // Địa chỉ giao hàng (text đầy đủ)
    private String note;                        // Ghi chú từ khách
    private Instant createdAt;                  // Thời gian tạo đơn
    private Instant updatedAt;                  // Thời gian cập nhật
}