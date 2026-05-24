package rikkei.edu.ex03.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rikkei.edu.ex03.annotation.RequireManagerApproval;
import rikkei.edu.ex03.annotation.RequireOtp;
import rikkei.edu.ex03.model.dto.PaymentRequest;
import rikkei.edu.ex03.model.dto.RefundRequest;
import rikkei.edu.ex03.model.entity.Transaction;
import rikkei.edu.ex03.repository.TransactionRepository;
import rikkei.edu.ex03.service.PaymentService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final TransactionRepository transactionRepository;

    @Override
    @Transactional
    public Transaction processDomesticPayment(PaymentRequest request) {
        Transaction transaction = Transaction.builder()
                .transactionCode(generateTransactionCode())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .type("DOMESTIC_PAYMENT")
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    @Transactional
    @RequireOtp
    public Transaction processInternationalPayment(PaymentRequest request) {
        Transaction transaction = Transaction.builder()
                .transactionCode(generateTransactionCode())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .type("INTERNATIONAL_PAYMENT")
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    @Transactional
    @RequireManagerApproval
    public Transaction processRefund(RefundRequest request) {
        Transaction oldTransaction = transactionRepository.findByTransactionCode(request.getTransactionCode())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giao dịch: " + request.getTransactionCode()));

        if (request.getAmount() > oldTransaction.getAmount()) {
            throw new RuntimeException("Số tiền hoàn không được lớn hơn số tiền giao dịch gốc");
        }

        Transaction refundTransaction = Transaction.builder()
                .transactionCode(generateTransactionCode())
                .amount(request.getAmount())
                .currency(oldTransaction.getCurrency())
                .type("REFUND")
                .build();

        return transactionRepository.save(refundTransaction);
    }

    private String generateTransactionCode() {
        return "TXN" + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 8)
                .toUpperCase();
    }
}