package com.firstclub.membership.rules;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class MonthlySpendRule implements TierRule {

    public boolean isSatisfied(UserStats stats) {
        return stats.getSpendLast30Days().compareTo(BigDecimal.valueOf(5000)) >= 0;
    }
}
