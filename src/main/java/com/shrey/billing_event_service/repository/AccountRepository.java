package com.shrey.billing_event_service.repository;

import com.shrey.billing_event_service.domain.Account;
import com.shrey.billing_event_service.domain.AccountStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(String accountNumber);

    List<Account> findByStatus(AccountStatus status);
}