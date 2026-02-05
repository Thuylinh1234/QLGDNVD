package com.example.QLGDNVD.repository;

import com.example.QLGDNVD.entity.Transaction;
import com.example.QLGDNVD.enums.ServiceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    boolean existsByCode(String code);

    List<Transaction> findByCustomer_NameContainingIgnoreCase(String name);

    List<Transaction> findByServiceType(ServiceType serviceType);

    List<Transaction> findByCustomer_NameContainingIgnoreCaseAndServiceType(
            String name, ServiceType serviceType);
}

