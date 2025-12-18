package com.isazm.ecommerce.payment;

import com.isazm.ecommerce.customer.CustomerResponse;
import com.isazm.ecommerce.order.PaymentMethod;

import java.math.BigDecimal;

public record PaymentRequest(
        BigDecimal amount,
        PaymentMethod paymentMethod,
        Integer orderId,
        String orderReference,
        CustomerResponse customer
) {
}
