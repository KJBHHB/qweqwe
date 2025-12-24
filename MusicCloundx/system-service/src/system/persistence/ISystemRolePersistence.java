package system.persistence;

import commons.data.DataPage;
import system.domain.PermissionDefine;
import system.domain.SystemRole;
import system.domain.UserRole;

import java.util.List;

public interface ISystemRolePersistence {
    void saveUserRole(UserRole userRole);

    boolean isRoleCodeExist(String roleCode);

    SystemRole getSystemRole(String roleCode);

    void saveSystemRole(SystemRole systemRole);

    void deleteUserRole(String... usernames);

    boolean isUserRoleExist(String userName, String roleCode);

    DataPage<SystemRole> findSystemRole(int pageNumber, int pageSize);

    void deleteRoleUsers(String... roleCodes);

    void deleteRolePermission(String... roleCodes);

    void deleteSystemRole(String... roleCodes);

    List<PermissionDefine> findRolePermissionDefine(String roleCode);

    List<SystemRole> findAllSystemRole();

    List<SystemRole> findSystemUserRole(String userName);
}
