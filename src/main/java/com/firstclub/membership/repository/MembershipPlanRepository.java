package com.firstclub.membership.repository;

import com.firstclub.membership.domain.MembershipPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MembershipPlanRepository extends JpaRepository<MembershipPlan, Long> {

    @Query("""
                SELECT p FROM MembershipPlan p
                WHERE p.id = :id AND p.active = true
            """)
    MembershipPlan findActive(Long id);
}
