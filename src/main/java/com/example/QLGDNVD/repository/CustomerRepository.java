package com.example.QLGDNVD.repository;

import com.example.QLGDNVD.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
