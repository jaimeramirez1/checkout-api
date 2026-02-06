package com.gmapex.checkout.api.dto;

import com.gmapex.checkout.domain.model.CartItem;

import java.math.BigDecimal;

public class CheckoutItemResponse {

    private String productId;
    private String name;
    private BigDecimal unitPrice;
    private int quantity;
    private BigDecimal lineTotal;

    public CheckoutItemResponse() {
    }

    public CheckoutItemResponse(String productId, String name, BigDecimal unitPrice, int quantity, BigDecimal lineTotal) {
        this.productId = productId;
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.lineTotal = lineTotal;
    }

    public static CheckoutItemResponse fromDomain(CartItem item) {
        return new CheckoutItemResponse(item.getProductId(), item.getName(), item.getUnitPrice(), item.getQuantity(), item.lineTotal());
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(BigDecimal lineTotal) {
        this.lineTotal = lineTotal;
    }
}
