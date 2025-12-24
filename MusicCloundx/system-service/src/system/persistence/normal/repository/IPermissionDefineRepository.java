package system.persistence.normal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import system.domain.PermissionDefine;

import java.util.List;

public interface IPermissionDefineRepository extends JpaRepository<PermissionDefine,String> {
    boolean existsByPermissionCode(String permissionCode);

    PermissionDefine getByPermissionCode(String permissionCode);

    void deleteByPermissionCodeIn(String[] permissionCodes);

    @Query("from #{#entityName} as p where p.permissionCode in (select s.permissionCode from Permission as s where s.roleCode=:roleCode)")
    List<PermissionDefine> findRolePermissionDefine(@Param("roleCode")String roleCode);
}
