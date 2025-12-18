package com.isazm.ecommerce.product;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PurchaseRequest(
        @NotNull(message = "Product should be present!")
        Integer productId,
        @Positive(message = "Quantity is mandatory!")
        double quantity
) {
}
