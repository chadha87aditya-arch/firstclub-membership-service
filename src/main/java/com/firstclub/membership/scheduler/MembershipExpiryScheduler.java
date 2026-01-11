package com.firstclub.membership.scheduler;

import com.firstclub.membership.domain.MembershipStatus;
import com.firstclub.membership.domain.UserMembership;
import com.firstclub.membership.repository.UserMembershipRepository;
import jakarta.transaction.Transactional;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MembershipExpiryScheduler {

    private final UserMembershipRepository repository;

    public MembershipExpiryScheduler(UserMembershipRepository repository) {
        this.repository = repository;
    }

    @Transactional
    @Scheduled(cron = "0 0 1 * * *") // runs daily at 1 AM
    public void expireMemberships() {
        List<UserMembership> expired =
                repository.findExpiredMemberships();

        expired.forEach(m -> m.setStatus(MembershipStatus.EXPIRED));
    }
}
