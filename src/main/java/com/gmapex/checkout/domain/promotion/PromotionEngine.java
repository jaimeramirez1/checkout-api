package com.gmapex.checkout.domain.promotion;

import com.gmapex.checkout.domain.model.Cart;
import com.gmapex.checkout.domain.model.Discount;

import java.util.ArrayList;
import java.util.List;

public class PromotionEngine {

    private final List<PromotionRule> rules;

    public PromotionEngine(List<PromotionRule> rules) {
        this.rules = List.copyOf(rules);
    }

    public List<Discount> apply(Cart cart) {
        List<Discount> discounts = new ArrayList<>();
        for (PromotionRule rule : rules) {
            discounts.addAll(rule.apply(cart));
        }
        return discounts;
    }
}
