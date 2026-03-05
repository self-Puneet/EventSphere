package cloud.nexiotech.eventsphere.repository;

import cloud.nexiotech.eventsphere.entities.OrganizationMember;
import cloud.nexiotech.eventsphere.entities.User;
import cloud.nexiotech.eventsphere.entities.enums.OrgMemberStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    OrganizationMember findTopByUserAndStatus(User user, OrgMemberStatus status);
}
