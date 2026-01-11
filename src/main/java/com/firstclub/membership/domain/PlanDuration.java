package com.firstclub.membership.domain;

public enum PlanDuration {

    MONTHLY(30),
    QUARTERLY(90),
    YEARLY(365);

    private final int validityDays;

    PlanDuration(int validityDays) {
        this.validityDays = validityDays;
    }

    public int getValidityDays() {
        return validityDays;
    }
}
