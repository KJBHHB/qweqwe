package system.service;

import commons.data.DataPage;
import system.domain.Permission;
import system.domain.PermissionDefine;
import system.domain.SystemRole;

import java.util.List;

public interface ISystemRoleService {
    String ID = "systemRoleService";

    void assignSystemRole(String userName, String... roleCode);

    boolean isRoleCodeExist(String roleCode);

    void addOrUpdateSystemRole(SystemRole systemRole);

    DataPage<SystemRole> findSystemRole(int pageNumber, int pageSize);

    void deleteSystemRole(String... roleCodes);

    SystemRole getSystemRole(String roleCode);

    List<PermissionDefine> findRolePermissionDefine(String roleCode);

    void reAssignPermission(String roleCode,String... permissionCodes);

    List<SystemRole> findAllSystemRole();

    List<SystemRole> findSystemUserRole(String userName);

    void reAssignSystemRole(String userName, String... roleCodes);
}
