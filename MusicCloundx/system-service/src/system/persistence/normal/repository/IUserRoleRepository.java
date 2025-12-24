package system.persistence.normal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.domain.UserRole;

public interface IUserRoleRepository extends JpaRepository<UserRole,String> {
    void deleteByUserNameIn(String[] usernames);

    boolean existsByUserNameAndRoleCode(String userName, String roleCode);

    void deleteByRoleCodeIn(String[] roleCodes);
}
