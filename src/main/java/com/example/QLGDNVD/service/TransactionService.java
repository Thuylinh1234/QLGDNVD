package com.example.QLGDNVD.service;

import com.example.QLGDNVD.dto.TransactionRequest;
import com.example.QLGDNVD.entity.Customer;
import com.example.QLGDNVD.entity.Transaction;
import com.example.QLGDNVD.enums.ServiceType;
import com.example.QLGDNVD.exception.ApiException;
import com.example.QLGDNVD.exception.ErrorCode;
import com.example.QLGDNVD.repository.CustomerRepository;
import com.example.QLGDNVD.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepo;
    private final CustomerRepository customerRepo;


    public List<Transaction> getAll(String customerName, ServiceType type) {

        List<Transaction> list;

        if (customerName != null && type != null) {
            list = transactionRepo
                    .findByCustomer_NameContainingIgnoreCaseAndServiceType(customerName, type);
        } else if (customerName != null) {
            list = transactionRepo
                    .findByCustomer_NameContainingIgnoreCase(customerName);
        } else if (type != null) {
            list = transactionRepo
                    .findByServiceType(type);
        } else {
            list = transactionRepo.findAll();
        }

        if (list.isEmpty()) {
            throw new ApiException(ErrorCode.NO_RESULT_FOUND);
        }

        return list;
    }


    public void create(TransactionRequest req) {

        // Trùng mã giao dịch
        if (transactionRepo.existsByCode(req.getCode())) {
            throw new ApiException(ErrorCode.TRANSACTION_CODE_EXISTED);
        }

        //Khách hàng phải tồn tại
        Customer customer = customerRepo.findById(req.getCustomerId())
                .orElseThrow(() -> new ApiException(ErrorCode.CUSTOMER_NOT_FOUND));

        // Ngày giao dịch > hiện tại
        if (!req.getTransactionDate().isAfter(LocalDate.now())) {
            throw new ApiException(ErrorCode.INVALID_TRANSACTION_DATE);
        }

        //  Đơn giá > 500.000
        if (req.getPrice() <= 500_000) {
            throw new ApiException(ErrorCode.INVALID_PRICE);
        }

        // Diện tích > 20
        if (req.getArea() <= 20) {
            throw new ApiException(ErrorCode.INVALID_AREA);
        }

        // Lưu giao dịch
        Transaction transaction = new Transaction();
        transaction.setCode(req.getCode());
        transaction.setServiceType(req.getServiceType());
        transaction.setTransactionDate(req.getTransactionDate());
        transaction.setPrice(req.getPrice());
        transaction.setArea(req.getArea());
        transaction.setCustomer(customer);

        transactionRepo.save(transaction);
    }
}
