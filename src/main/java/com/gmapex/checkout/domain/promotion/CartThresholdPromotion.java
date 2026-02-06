package com.gmapex.checkout.domain.promotion;

import com.gmapex.checkout.domain.model.Cart;
import com.gmapex.checkout.domain.model.Discount;
import com.gmapex.checkout.domain.model.DiscountType;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class CartThresholdPromotion implements PromotionRule {

    private final BigDecimal threshold;
    private final BigDecimal percentage;
    private final String label;

    public CartThresholdPromotion(BigDecimal threshold, BigDecimal percentage, String label) {
        if (threshold == null || threshold.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("threshold must be positive");
        }
        if (percentage == null || percentage.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("percentage must be non-negative");
        }
        this.threshold = threshold;
        this.percentage = percentage;
        this.label = label;
    }

    @Override
    public List<Discount> apply(Cart cart) {
        BigDecimal subtotal = cart.subtotal();
        if (subtotal.compareTo(threshold) < 0) {
            return List.of();
        }
        BigDecimal discountAmount = subtotal.multiply(percentage).setScale(2, RoundingMode.HALF_UP);
        if (discountAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return List.of();
        }
        return List.of(new Discount(label, discountAmount, DiscountType.PROMOTION));
    }
}
