package com.isazm.ecommerce.product;

import com.isazm.ecommerce.category.Category;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequest(
         int id,
         @NotNull(message = "Product name is required!")
         String name,
         @NotNull(message = "Product description is required!")
         String description,
         @Positive(message = "Available quantity should be positive!")
         double availableQuantity,
         @Positive(message = "Price should be positive!")
         BigDecimal price,
         @NotNull(message = "Category is required!")
         int categoryId
) {
}
