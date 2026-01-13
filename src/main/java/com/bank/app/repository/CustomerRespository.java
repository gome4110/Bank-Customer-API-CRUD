package com.bank.app.repository;

import com.bank.app.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CustomerRespository extends JpaRepository<Customer, Long> {
}
