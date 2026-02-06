package com.gmapex.checkout.api.dto;

import com.gmapex.checkout.domain.model.Discount;
import com.gmapex.checkout.domain.model.DiscountType;

import java.math.BigDecimal;

public class DiscountResponse {

    private String label;
    private BigDecimal amount;
    private DiscountType type;

    public DiscountResponse() {
    }

    public DiscountResponse(String label, BigDecimal amount, DiscountType type) {
        this.label = label;
        this.amount = amount;
        this.type = type;
    }

    public static DiscountResponse fromDomain(Discount discount) {
        return new DiscountResponse(discount.getLabel(), discount.getAmount(), discount.getType());
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public DiscountType getType() {
        return type;
    }

    public void setType(DiscountType type) {
        this.type = type;
    }
}
