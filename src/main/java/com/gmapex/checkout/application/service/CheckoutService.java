package com.gmapex.checkout.application.service;

import com.gmapex.checkout.domain.model.Cart;
import com.gmapex.checkout.domain.model.CheckoutSummary;
import com.gmapex.checkout.domain.model.Discount;
import com.gmapex.checkout.domain.payment.PaymentDiscountService;
import com.gmapex.checkout.domain.payment.PaymentMethod;
import com.gmapex.checkout.domain.promotion.PromotionEngine;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CheckoutService {

    private final PromotionEngine promotionEngine;
    private final PaymentDiscountService paymentDiscountService;

    public CheckoutService(PromotionEngine promotionEngine, PaymentDiscountService paymentDiscountService) {
        this.promotionEngine = promotionEngine;
        this.paymentDiscountService = paymentDiscountService;
    }

    public CheckoutSummary checkout(Cart cart, PaymentMethod paymentMethod) {
        List<Discount> discounts = new ArrayList<>(promotionEngine.apply(cart));

        BigDecimal promotionalTotal = discounts.stream()
                .map(Discount::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal baseForPayment = cart.subtotal().subtract(promotionalTotal);
        if (baseForPayment.compareTo(BigDecimal.ZERO) < 0) {
            baseForPayment = BigDecimal.ZERO;
        }

        paymentDiscountService.calculate(baseForPayment, paymentMethod)
                .ifPresent(discounts::add);

        return new CheckoutSummary(cart, discounts);
    }
}
