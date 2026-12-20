package com.shrey.billing_event_service.config;

import com.shrey.billing_event_service.domain.Account;
import com.shrey.billing_event_service.domain.AccountStatus;
import com.shrey.billing_event_service.domain.RatePlan;
import com.shrey.billing_event_service.repository.AccountRepository;
import com.shrey.billing_event_service.repository.RatePlanRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final RatePlanRepository ratePlanRepository;
    private final AccountRepository accountRepository;

    @Override
    @Transactional
    public void run(String... args) {
        if (ratePlanRepository.count() > 0) {
            log.info("Seed data already present, skipping");
            return;
        }

        RatePlan basic = plan("Basic", "20.00", "0.0200", "0.1000", "0.0500");
        RatePlan plus = plan("Plus", "45.00", "0.0100", "0.0500", "0.0200");
        RatePlan unlimited = plan("Unlimited", "80.00", "0.0000", "0.0000", "0.0000");
        List<RatePlan> plans = ratePlanRepository.saveAll(List.of(basic, plus, unlimited));

        for (int i = 1; i <= 20; i++) {
            Account account = new Account();
            account.setAccountNumber(String.format("ACC-%06d", 100000 + i));
            account.setCustomerName("Customer " + i);
            account.setRatePlan(plans.get(i % plans.size()));
            account.setStatus(i % 10 == 0 ? AccountStatus.SUSPENDED : AccountStatus.ACTIVE);
            accountRepository.save(account);
        }
        log.info("Seeded {} rate plans and 20 accounts", plans.size());
    }

    private RatePlan plan(String name, String fee, String dataRate, String callRate, String smsRate) {
        RatePlan p = new RatePlan();
        p.setName(name);
        p.setMonthlyFee(new BigDecimal(fee));
        p.setDataRatePerMb(new BigDecimal(dataRate));
        p.setCallRatePerMinute(new BigDecimal(callRate));
        p.setSmsRate(new BigDecimal(smsRate));
        return p;
    }
}