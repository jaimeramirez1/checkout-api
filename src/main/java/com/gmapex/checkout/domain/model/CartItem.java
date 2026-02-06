package com.gmapex.checkout.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

public class CartItem {

    private final String productId;
    private final String name;
    private final BigDecimal unitPrice;
    private final int quantity;

    public CartItem(String productId, String name, BigDecimal unitPrice, int quantity) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("productId is required");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("unitPrice must be non-negative");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
        this.productId = productId;
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal lineTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CartItem cartItem = (CartItem) o;
        return quantity == cartItem.quantity && productId.equals(cartItem.productId) && name.equals(cartItem.name) && unitPrice.compareTo(cartItem.unitPrice) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, name, unitPrice, quantity);
    }
}
