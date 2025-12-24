package system.service;

import commons.data.DataPage;
import system.domain.PermissionDefine;

import java.util.List;

public interface IPermissionService {
    String ID = "permissionService";

    void assignPermission(String roleCode, String... permissionCode);

    boolean isPermissionCodeExist(String permissionCode);

    void addOrUpdatePermissionDefine(PermissionDefine permissionDefine);

    List<String> findUserPermission(String username);

    DataPage<PermissionDefine> findPermissionDefine(int pageNumber, int pageSize);

    void deletePermissionDefine(String... permissionCodes);

    PermissionDefine getPermissionDefine(String permissionCode);

    List<PermissionDefine> findAllPermissionDefine();
}
