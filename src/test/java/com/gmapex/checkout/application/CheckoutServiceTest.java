package com.gmapex.checkout.application;

import com.gmapex.checkout.application.service.CheckoutService;
import com.gmapex.checkout.domain.model.Cart;
import com.gmapex.checkout.domain.model.CartItem;
import com.gmapex.checkout.domain.model.CheckoutSummary;
import com.gmapex.checkout.domain.model.Discount;
import com.gmapex.checkout.domain.payment.PaymentDiscountService;
import com.gmapex.checkout.domain.payment.PaymentMethod;
import com.gmapex.checkout.domain.promotion.CartThresholdPromotion;
import com.gmapex.checkout.domain.promotion.ProductPercentagePromotion;
import com.gmapex.checkout.domain.promotion.PromotionEngine;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class CheckoutServiceTest {

    @Test
    void applies_promotions_and_payment_discount() {
        PromotionEngine engine = new PromotionEngine(List.of(
                new ProductPercentagePromotion("SKU-RED-WINE", new BigDecimal("0.10"), "10% off en vino tinto"),
                new CartThresholdPromotion(new BigDecimal("100.00"), new BigDecimal("0.05"), "5% off por superar $100")
        ));
        PaymentDiscountService paymentService = new PaymentDiscountService(Map.of(
                PaymentMethod.DEBIT, new BigDecimal("0.10")
        ));
        CheckoutService checkoutService = new CheckoutService(engine, paymentService);

        Cart cart = new Cart(List.of(
                new CartItem("SKU-RED-WINE", "Vino Tinto", new BigDecimal("50.00"), 2),
                new CartItem("BREAD", "Pan integral", new BigDecimal("20.00"), 1)
        ));

        CheckoutSummary summary = checkoutService.checkout(cart, PaymentMethod.DEBIT);

        assertThat(summary.getSubtotal()).isEqualByComparingTo("120.00");
        assertThat(summary.getTotal()).isEqualByComparingTo("93.60");

        BigDecimal promotionDiscounts = summary.getDiscounts().stream()
                .filter(d -> d.getType() == com.gmapex.checkout.domain.model.DiscountType.PROMOTION)
                .map(Discount::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        assertThat(promotionDiscounts).isEqualByComparingTo("16.00");

        BigDecimal paymentDiscount = summary.getDiscounts().stream()
                .filter(d -> d.getType() == com.gmapex.checkout.domain.model.DiscountType.PAYMENT)
                .map(Discount::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        assertThat(paymentDiscount).isEqualByComparingTo("10.40");
    }
}
