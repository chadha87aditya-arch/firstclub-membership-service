package com.firstclub.membership.service;

import com.firstclub.membership.domain.*;
import com.firstclub.membership.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class MembershipService {

    private final UserMembershipRepository membershipRepo;
    private final MembershipPlanRepository planRepo;
    private final MembershipTierRepository tierRepo;

    public MembershipService(
            UserMembershipRepository membershipRepo,
            MembershipPlanRepository planRepo,
            MembershipTierRepository tierRepo) {

        this.membershipRepo = membershipRepo;
        this.planRepo = planRepo;
        this.tierRepo = tierRepo;
    }

    @Transactional
    public UserMembership subscribe(Long userId, Long planId, Long tierId) {

        if (membershipRepo.findByUserId(userId).isPresent()) {
            throw new IllegalStateException("Membership already exists");
        }

        MembershipPlan plan = planRepo.findActive(planId);
        MembershipTier tier = tierRepo.findActive(tierId);

        LocalDate now = LocalDate.now();

        UserMembership membership = new UserMembership();
        membership.setUserId(userId);
        membership.setPlan(plan);
        membership.setTier(tier);
        membership.setStartDate(now);
        membership.setExpiryDate(
                now.plusDays(plan.getDuration().getValidityDays())
        );
        membership.setStatus(MembershipStatus.ACTIVE);

        return membershipRepo.save(membership);
    }

    @Transactional
    public UserMembership upgradeTier(Long userId, Long tierId) {

        UserMembership membership = membershipRepo.lockByUserId(userId);
        MembershipTier newTier = tierRepo.findActive(tierId);

        if (newTier.getPriority() <= membership.getTier().getPriority()) {
            throw new IllegalArgumentException("Invalid upgrade");
        }

        membership.setTier(newTier);
        return membership;
    }

    @Transactional
    public void cancel(Long userId) {
        UserMembership membership = membershipRepo.lockByUserId(userId);
        membership.setStatus(MembershipStatus.CANCELLED);
    }
}
