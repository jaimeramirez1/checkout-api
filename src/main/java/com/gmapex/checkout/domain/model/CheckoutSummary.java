package com.gmapex.checkout.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.List;

public class CheckoutSummary {

    private final Cart cart;
    private final List<Discount> discounts;
    private final BigDecimal subtotal;
    private final BigDecimal totalDiscount;
    private final BigDecimal total;

    public CheckoutSummary(Cart cart, List<Discount> discounts) {
        this.cart = cart;
        this.discounts = List.copyOf(discounts);
        this.subtotal = cart.subtotal().setScale(2, RoundingMode.HALF_UP);
        this.totalDiscount = this.discounts.stream()
                .map(Discount::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        this.total = subtotal.subtract(totalDiscount).setScale(2, RoundingMode.HALF_UP);
    }

    public Cart getCart() {
        return cart;
    }

    public List<Discount> getDiscounts() {
        return Collections.unmodifiableList(discounts);
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getTotalDiscount() {
        return totalDiscount;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
