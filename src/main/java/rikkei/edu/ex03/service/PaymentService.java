package rikkei.edu.ex03.service;


import rikkei.edu.ex03.model.dto.PaymentRequest;
import rikkei.edu.ex03.model.dto.RefundRequest;
import rikkei.edu.ex03.model.entity.Transaction;

public interface PaymentService {

    Transaction processDomesticPayment(PaymentRequest request);

    Transaction processInternationalPayment(PaymentRequest request);

    Transaction processRefund(RefundRequest request);
}