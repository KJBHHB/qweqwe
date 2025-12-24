package system.persistence.normal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import system.domain.Permission;

import java.util.List;

public interface IPermissionRepository extends JpaRepository<Permission,String> {
    @Query("select distinct p.permissionCode from Permission as p where p.roleCode in (select u.roleCode from UserRole as u where u.userName=:username)")
    List<String> findUserPermission(@Param("username") String username);

    boolean existsByRoleCodeAndPermissionCode(String roleCode, String permissionCode);

    void deleteByPermissionCodeIn(String[] permissionCodes);

    void deleteByRoleCodeIn(String[] roleCodes);
}
