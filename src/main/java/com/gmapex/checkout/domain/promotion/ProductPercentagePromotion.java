package com.gmapex.checkout.domain.promotion;

import com.gmapex.checkout.domain.model.Cart;
import com.gmapex.checkout.domain.model.CartItem;
import com.gmapex.checkout.domain.model.Discount;
import com.gmapex.checkout.domain.model.DiscountType;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class ProductPercentagePromotion implements PromotionRule {

    private final String targetProductId;
    private final BigDecimal percentage; // e.g., 0.10 for 10%
    private final String label;

    public ProductPercentagePromotion(String targetProductId, BigDecimal percentage, String label) {
        if (percentage == null || percentage.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("percentage must be non-negative");
        }
        this.targetProductId = targetProductId;
        this.percentage = percentage;
        this.label = label;
    }

    @Override
    public List<Discount> apply(Cart cart) {
        BigDecimal matchingTotal = cart.getItems().stream()
                .filter(item -> item.getProductId().equalsIgnoreCase(targetProductId))
                .map(CartItem::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (matchingTotal.compareTo(BigDecimal.ZERO) <= 0) {
            return List.of();
        }

        BigDecimal discountAmount = matchingTotal.multiply(percentage).setScale(2, RoundingMode.HALF_UP);
        if (discountAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return List.of();
        }
        return List.of(new Discount(label, discountAmount, DiscountType.PROMOTION));
    }
}
