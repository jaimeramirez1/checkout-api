package com.gmapex.checkout.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Discount {

    private final String label;
    private final BigDecimal amount;
    private final DiscountType type;

    public Discount(String label, BigDecimal amount, DiscountType type) {
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("label is required");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("amount must be non-negative");
        }
        this.label = label;
        this.amount = amount;
        this.type = Objects.requireNonNull(type, "type is required");
    }

    public String getLabel() {
        return label;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public DiscountType getType() {
        return type;
    }
}
