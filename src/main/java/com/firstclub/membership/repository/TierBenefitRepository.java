package com.firstclub.membership.repository;

import com.firstclub.membership.domain.TierBenefit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TierBenefitRepository extends JpaRepository<TierBenefit, Long> {

    @Query("""
                SELECT b FROM TierBenefit b
                WHERE b.tier.id = :tierId
            """)
    List<TierBenefit> findByTierId(Long tierId);
}
