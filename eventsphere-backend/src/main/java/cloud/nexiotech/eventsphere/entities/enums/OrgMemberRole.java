package cloud.nexiotech.eventsphere.entities.enums;

/// roles - owner, admin, member, guest
/// ower - full access of all resources of org, creator of the org
/// admin - same perms as owner but except for org level permission and settings
/// member - employees / student / part of organization
/// guest - external user, not a part of any organization

public enum OrgMemberRole {
    OWNER,
    ADMIN,
    MEMBER,
    GUEST
}