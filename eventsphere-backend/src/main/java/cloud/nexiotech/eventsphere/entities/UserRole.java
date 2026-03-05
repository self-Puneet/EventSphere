package cloud.nexiotech.eventsphere.entities;

import cloud.nexiotech.eventsphere.entities.enums.OrgMemberRole;
import cloud.nexiotech.eventsphere.entities.enums.OrgMemberRoleStatus;
import cloud.nexiotech.eventsphere.entities.enums.OrgMemberStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "user_roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRole {

    @Id
    @Column(nullable = false, updatable = false)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_member_id", nullable = false)
    private OrganizationMember organizationMember;

    @Enumerated(EnumType.STRING)
    @Column(name = "role_name", nullable = false)
    private OrgMemberRole roleName;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private OrgMemberRoleStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_by_member_id", referencedColumnName = "id")
    private OrganizationMember assignedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "action_by_member_id", referencedColumnName = "id")
    private OrganizationMember actionedBy;

    @Column(name = "assigned_at")
    private Instant assignedAt;

    @Column(name = "action_at", nullable = false)
    private Instant actionAt;

    @PrePersist
    protected void onCreate() {
        actionAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        actionAt = Instant.now();
    }
}
