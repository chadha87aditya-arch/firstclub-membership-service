package com.firstclub.membership.repository;

import com.firstclub.membership.domain.MembershipTier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MembershipTierRepository extends JpaRepository<MembershipTier, Long> {

    @Query("""
                SELECT t FROM MembershipTier t
                WHERE t.active = true
                ORDER BY t.priority DESC
            """)
    List<MembershipTier> findAllActive();

    @Query("""
                SELECT t FROM MembershipTier t
                WHERE t.id = :id AND t.active = true
            """)
    MembershipTier findActive(Long id);
}
