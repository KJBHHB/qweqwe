package system.persistence;

import commons.data.DataPage;
import system.domain.Permission;
import system.domain.PermissionDefine;

import java.util.List;

public interface IPermissionPersistence {
    void savePermission(Permission permission);

    boolean isPermissionCodeExist(String permissionCode);

    PermissionDefine getPermissionDefine(String permissionCode);

    void savePermissionDefine(PermissionDefine permissionDefine);

    List<String> findUserPermission(String username);

    boolean isPermissionExist(String roleCode, String permissionCode);

    DataPage<PermissionDefine> findPermissionDefine(int pageNumber, int pageSize);

    void deletePermission(String... permissionCodes);

    void deletePermissionDefine(String... permissionCodes);

    List<PermissionDefine> findAllPermissionDefine();
}
