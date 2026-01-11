package com.firstclub.membership.service;

import com.firstclub.membership.domain.BenefitType;
import com.firstclub.membership.domain.MembershipTier;
import com.firstclub.membership.domain.TierBenefit;
import com.firstclub.membership.repository.TierBenefitRepository;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class BenefitResolverService {

    private final TierBenefitRepository benefitRepository;

    public BenefitResolverService(TierBenefitRepository benefitRepository) {
        this.benefitRepository = benefitRepository;
    }

    public Map<BenefitType, String> resolveBenefits(MembershipTier tier) {

        List<TierBenefit> benefits = benefitRepository.findByTierId(tier.getId());

        Map<BenefitType, String> resolved = new EnumMap<>(BenefitType.class);

        for (TierBenefit benefit : benefits) {
            resolved.put(benefit.getBenefitType(), benefit.getBenefitValue());
        }

        return resolved;
    }
}
