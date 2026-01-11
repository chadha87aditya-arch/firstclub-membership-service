package com.firstclub.membership.rules;

import org.springframework.stereotype.Component;

@Component
public class OrderCountRule implements TierRule {

    public boolean isSatisfied(UserStats stats) {
        return stats.getOrdersLast30Days() >= 10;
    }
}
