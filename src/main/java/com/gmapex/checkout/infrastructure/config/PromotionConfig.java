package com.gmapex.checkout.infrastructure.config;

import com.gmapex.checkout.domain.payment.PaymentDiscountService;
import com.gmapex.checkout.domain.payment.PaymentMethod;
import com.gmapex.checkout.domain.promotion.CartThresholdPromotion;
import com.gmapex.checkout.domain.promotion.ProductPercentagePromotion;
import com.gmapex.checkout.domain.promotion.PromotionEngine;
import com.gmapex.checkout.domain.promotion.PromotionRule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Configuration
public class PromotionConfig {

    @Bean
    public PromotionEngine promotionEngine() {
        List<PromotionRule> rules = List.of(
                new ProductPercentagePromotion("SKU-RED-WINE", new BigDecimal("0.10"), "10% off en vino tinto"),
                new CartThresholdPromotion(new BigDecimal("100.00"), new BigDecimal("0.05"), "5% off por superar $100")
        );
        return new PromotionEngine(rules);
    }

    @Bean
    public PaymentDiscountService paymentDiscountService() {
        Map<PaymentMethod, BigDecimal> discounts = Map.of(
                PaymentMethod.DEBIT, new BigDecimal("0.10"),
                PaymentMethod.CASH, new BigDecimal("0.05"),
                PaymentMethod.DIGITAL_WALLET, new BigDecimal("0.03")
        );
        return new PaymentDiscountService(discounts);
    }
}
