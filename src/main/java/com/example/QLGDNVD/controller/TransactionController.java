package com.example.QLGDNVD.controller;

import com.example.QLGDNVD.dto.TransactionRequest;
import com.example.QLGDNVD.entity.Transaction;
import com.example.QLGDNVD.enums.ServiceType;
import com.example.QLGDNVD.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    // GET danh sách + tìm kiếm
    @GetMapping
    public List<Transaction> getTransactions(
            @RequestParam(required = false) String customerName,
            @RequestParam(required = false) ServiceType serviceType
    ) {
        return transactionService.getAll(customerName, serviceType);
    }

    // POST thêm mới
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody TransactionRequest req) {
        transactionService.create(req);
        return ResponseEntity.ok("Thêm giao dịch thành công");
    }
}
