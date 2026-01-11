package com.firstclub.membership.controller;

import com.firstclub.membership.domain.UserMembership;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.repository.MembershipPlanRepository;
import com.firstclub.membership.repository.MembershipTierRepository;
import com.firstclub.membership.repository.UserMembershipRepository;
import com.firstclub.membership.service.BenefitResolverService;
import com.firstclub.membership.service.MembershipService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/membership")
public class MembershipController {

    private final MembershipService service;
    private final UserMembershipRepository repo;
    private final MembershipPlanRepository planRepo;
    private final MembershipTierRepository tierRepo;
    private final BenefitResolverService benefitResolverService;

    public MembershipController(MembershipService service, UserMembershipRepository repo, MembershipPlanRepository planRepo, MembershipTierRepository tierRepo, BenefitResolverService benefitResolverService) {

        this.service = service;
        this.repo = repo;
        this.planRepo = planRepo;
        this.tierRepo = tierRepo;
        this.benefitResolverService = benefitResolverService;
    }

    @GetMapping("/plans")
    public Object plans() {
        return planRepo.findAll();
    }

    @GetMapping("/tiers")
    public Object tiers() {
        return tierRepo.findAllActive();
    }

    @PostMapping("/subscribe")
    public UserMembership subscribe(@RequestBody SubscribeRequest req) {
        return service.subscribe(req.userId(), req.planId(), req.tierId());
    }

    @PutMapping("/{userId}/upgrade/{tierId}")
    public UserMembership upgrade(@PathVariable Long userId, @PathVariable Long tierId) {
        return service.upgradeTier(userId, tierId);
    }

    @DeleteMapping("/{userId}")
    public void cancel(@PathVariable Long userId) {
        service.cancel(userId);
    }

    @GetMapping("/{userId}")
    public UserMembership status(@PathVariable Long userId) {
        return repo.findByUserId(userId).orElse(null);
    }

    @GetMapping("/{userId}/benefits")
    public Object benefits(@PathVariable Long userId) {
        UserMembership membership = repo.findByUserId(userId).orElseThrow();
        return benefitResolverService.resolveBenefits(membership.getTier());
    }

}
