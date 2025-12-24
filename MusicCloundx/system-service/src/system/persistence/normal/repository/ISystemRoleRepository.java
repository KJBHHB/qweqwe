package system.persistence.normal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import system.domain.SystemRole;

import java.util.List;

public interface ISystemRoleRepository extends JpaRepository<SystemRole,String> {
    boolean existsByRoleCode(String roleCode);

    SystemRole getSystemRoleByRoleCode(String roleCode);

    void deleteByRoleCodeIn(String[] roleCodes);

    @Query("from #{#entityName} as role where role.roleCode in (select r.roleCode from UserRole as r where r.userName=:userName)")
    List<SystemRole> findSystemUserRole(@Param("userName") String userName);
}
