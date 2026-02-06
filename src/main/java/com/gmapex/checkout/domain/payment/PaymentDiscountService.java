package com.gmapex.checkout.domain.payment;

import com.gmapex.checkout.domain.model.Discount;
import com.gmapex.checkout.domain.model.DiscountType;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.Optional;

public class PaymentDiscountService {

    private final Map<PaymentMethod, BigDecimal> paymentDiscounts;

    public PaymentDiscountService(Map<PaymentMethod, BigDecimal> paymentDiscounts) {
        this.paymentDiscounts = Map.copyOf(paymentDiscounts);
    }

    public Optional<Discount> calculate(BigDecimal baseAmount, PaymentMethod method) {
        BigDecimal percentage = paymentDiscounts.get(method);
        if (percentage == null || percentage.compareTo(BigDecimal.ZERO) <= 0) {
            return Optional.empty();
        }
        BigDecimal discountAmount = baseAmount.multiply(percentage).setScale(2, RoundingMode.HALF_UP);
        if (discountAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return Optional.empty();
        }
        String label = "Descuento por " + method.name().toLowerCase().replace('_', ' ');
        return Optional.of(new Discount(label, discountAmount, DiscountType.PAYMENT));
    }
}
