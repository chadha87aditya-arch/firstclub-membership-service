package com.firstclub.membership.repository;

import com.firstclub.membership.domain.MembershipStatus;
import com.firstclub.membership.domain.UserMembership;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserMembershipRepository extends JpaRepository<UserMembership, Long> {

    Optional<UserMembership> findByUserId(Long userId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
                SELECT u FROM UserMembership u
                WHERE u.userId = :userId
            """)
    UserMembership lockByUserId(Long userId);

    @Query("""
                SELECT u FROM UserMembership u
                WHERE u.status = :status
            """)
    List<UserMembership> findByStatus(MembershipStatus status);

    @Query("""
                SELECT u FROM UserMembership u
                WHERE u.status = 'ACTIVE'
                  AND u.expiryDate < CURRENT_DATE
            """)
    List<UserMembership> findExpiredMemberships();
}
