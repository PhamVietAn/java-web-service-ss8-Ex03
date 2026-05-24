package rikkei.edu.ex03.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import rikkei.edu.ex03.model.dto.PaymentRequest;
import rikkei.edu.ex03.model.dto.RefundRequest;
import rikkei.edu.ex03.model.entity.Transaction;
import rikkei.edu.ex03.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public Transaction processDomesticPayment(
            @Valid @RequestBody PaymentRequest request
    ) {
        return paymentService.processDomesticPayment(request);
    }

    @PostMapping("/international")
    public Transaction processInternationalPayment(
            @Valid @RequestBody PaymentRequest request
    ) {
        return paymentService.processInternationalPayment(request);
    }

    @PostMapping("/refund")
    public Transaction processRefund(
            @Valid @RequestBody RefundRequest request
    ) {
        return paymentService.processRefund(request);
    }
}