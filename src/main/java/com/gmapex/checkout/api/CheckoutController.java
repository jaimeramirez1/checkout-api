package com.gmapex.checkout.api;

import com.gmapex.checkout.api.dto.CheckoutItemRequest;
import com.gmapex.checkout.api.dto.CheckoutRequest;
import com.gmapex.checkout.api.dto.CheckoutResponse;
import com.gmapex.checkout.application.service.CheckoutService;
import com.gmapex.checkout.domain.model.Cart;
import com.gmapex.checkout.domain.model.CartItem;
import com.gmapex.checkout.domain.payment.PaymentMethod;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {

    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public CheckoutResponse checkout(@Valid @RequestBody CheckoutRequest request) {
        Cart cart = new Cart(mapItems(request.getItems()));
        PaymentMethod paymentMethod = parsePaymentMethod(request.getPaymentMethod());
        return CheckoutResponse.fromDomain(checkoutService.checkout(cart, paymentMethod));
    }

    private PaymentMethod parsePaymentMethod(String raw) {
        try {
            return PaymentMethod.valueOf(raw.trim().toUpperCase());
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Medio de pago no soportado: " + raw);
        }
    }

    private List<CartItem> mapItems(List<CheckoutItemRequest> itemRequests) {
        return itemRequests.stream()
                .map(req -> new CartItem(req.getProductId(), req.getName(), req.getUnitPrice(), req.getQuantity()))
                .toList();
    }
}
