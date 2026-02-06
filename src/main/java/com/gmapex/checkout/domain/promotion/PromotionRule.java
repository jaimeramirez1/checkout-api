package com.gmapex.checkout.domain.promotion;

import com.gmapex.checkout.domain.model.Cart;
import com.gmapex.checkout.domain.model.Discount;

import java.util.List;

public interface PromotionRule {
    List<Discount> apply(Cart cart);
}
