package com.firstclub.membership.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(
        name = "user_membership",
        uniqueConstraints = @UniqueConstraint(columnNames = "userId")
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserMembership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    @ManyToOne
    private MembershipPlan plan;

    @ManyToOne
    private MembershipTier tier;

    private LocalDate startDate;
    private LocalDate expiryDate;

    @Enumerated(EnumType.STRING)
    private MembershipStatus status;

    @Version
    private Long version;
}
