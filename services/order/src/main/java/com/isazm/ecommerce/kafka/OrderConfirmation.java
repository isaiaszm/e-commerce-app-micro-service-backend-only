package com.isazm.ecommerce.kafka;

import com.isazm.ecommerce.customer.CustomerResponse;
import com.isazm.ecommerce.order.PaymentMethod;
import com.isazm.ecommerce.product.PurchaseResponse;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        CustomerResponse customer,
        List<PurchaseResponse> products
) {
}
