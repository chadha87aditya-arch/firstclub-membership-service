package com.firstclub.membership.rules;

public interface TierRule {
    boolean isSatisfied(UserStats stats);
}
