package com.firstclub.membership.service;

import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.rules.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TierEvaluationService {

    private final List<TierRule> rules;

    public TierEvaluationService(List<TierRule> rules) {
        this.rules = rules;
    }

    public MembershipTier evaluate(UserStats stats, List<MembershipTier> tiers) {
        return tiers.stream()
                .sorted(Comparator.comparingInt(MembershipTier::getPriority).reversed())
                .filter(t -> rules.stream().allMatch(r -> r.isSatisfied(stats)))
                .findFirst()
                .orElse(null);
    }
}
