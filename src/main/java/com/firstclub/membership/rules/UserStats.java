package com.firstclub.membership.rules;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserStats {

    private int ordersLast30Days;
    private BigDecimal spendLast30Days;

    public int getOrdersLast30Days() {
        return ordersLast30Days;
    }

    public BigDecimal getSpendLast30Days() {
        return spendLast30Days;
    }

}
