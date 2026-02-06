package com.gmapex.checkout.api.dto;

import com.gmapex.checkout.domain.model.CheckoutSummary;
import com.gmapex.checkout.domain.model.Discount;

import java.math.BigDecimal;
import java.util.List;

public class CheckoutResponse {

    private List<CheckoutItemResponse> items;
    private List<DiscountResponse> discounts;
    private BigDecimal subtotal;
    private BigDecimal totalDiscount;
    private BigDecimal total;

    public CheckoutResponse() {
    }

    public CheckoutResponse(List<CheckoutItemResponse> items, List<DiscountResponse> discounts, BigDecimal subtotal, BigDecimal totalDiscount, BigDecimal total) {
        this.items = items;
        this.discounts = discounts;
        this.subtotal = subtotal;
        this.totalDiscount = totalDiscount;
        this.total = total;
    }

    public static CheckoutResponse fromDomain(CheckoutSummary summary) {
        List<CheckoutItemResponse> itemResponses = summary.getCart().getItems().stream()
                .map(CheckoutItemResponse::fromDomain)
                .toList();

        List<DiscountResponse> discountResponses = summary.getDiscounts().stream()
                .map(DiscountResponse::fromDomain)
                .toList();

        return new CheckoutResponse(
                itemResponses,
                discountResponses,
                summary.getSubtotal(),
                summary.getTotalDiscount(),
                summary.getTotal()
        );
    }

    public List<CheckoutItemResponse> getItems() {
        return items;
    }

    public void setItems(List<CheckoutItemResponse> items) {
        this.items = items;
    }

    public List<DiscountResponse> getDiscounts() {
        return discounts;
    }

    public void setDiscounts(List<DiscountResponse> discounts) {
        this.discounts = discounts;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getTotalDiscount() {
        return totalDiscount;
    }

    public void setTotalDiscount(BigDecimal totalDiscount) {
        this.totalDiscount = totalDiscount;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
