package cloud.nexiotech.eventsphere.entities;

import cloud.nexiotech.eventsphere.entities.enums.Permission;
import cloud.nexiotech.eventsphere.entities.enums.PermissionSource;
import cloud.nexiotech.eventsphere.entities.enums.PermissionStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "user_permissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserPermission {

    @Id
    @Column(nullable = false, updatable = false)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_member_id", nullable = false)
    private OrganizationMember organizationMember;

    @Enumerated(EnumType.STRING)
    @Column(name = "permission", nullable = false)
    private Permission permission;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "source")
    private PermissionSource source;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "permission_status")
    private PermissionStatus permissionStatus;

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
