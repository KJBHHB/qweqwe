package system.service.normal;

import commons.audit.AuditEntity;
import commons.data.DataPage;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.domain.Permission;
import system.domain.PermissionDefine;
import system.domain.SystemRole;
import system.domain.UserRole;
import system.persistence.IPermissionPersistence;
import system.persistence.ISystemRolePersistence;
import system.service.ISystemRoleService;

import java.util.List;

@Service(ISystemRoleService.ID)
@Transactional(readOnly = true)
public class SystemRoleService implements ISystemRoleService {
    @Autowired
    private ISystemRolePersistence systemRolePersistence;
    @Autowired
    private IPermissionPersistence permissionPersistence;
    @Override
    @Transactional(readOnly = false)
    public void assignSystemRole(String userName, String... roleCodes) {
        for(String roleCode : roleCodes) {
            if (!this.systemRolePersistence.isUserRoleExist(userName,roleCode)){
                UserRole userRole = new UserRole();
                userRole.setUserName(userName);
                userRole.setRoleCode(roleCode);
                this.systemRolePersistence.saveUserRole(userRole);
            }
        }
    }

    @Override
    public boolean isRoleCodeExist(String roleCode) {
        return this.systemRolePersistence.isRoleCodeExist(roleCode);
    }

    @Override
    @Transactional(readOnly = false)
    public void addOrUpdateSystemRole(SystemRole systemRole) {
        String roleCode=systemRole.getRoleCode();
        SystemRole dbRole=this.systemRolePersistence.getSystemRole(roleCode);
        if (dbRole==null) {
            dbRole=systemRole;
        }else {
            String[] ignoreProperties= ArrayUtils.addAll(AuditEntity.PROPERTY_NAMES,"roleId");
            BeanUtils.copyProperties(systemRole,dbRole,ignoreProperties);
        }
        this.systemRolePersistence.saveSystemRole(dbRole);
    }

    @Override
    public DataPage<SystemRole> findSystemRole(int pageNumber, int pageSize) {
        return this.systemRolePersistence.findSystemRole(pageNumber,pageSize);
    }

    @Override
    @Transactional(readOnly = false)
    public void deleteSystemRole(String... roleCodes) {
        this.systemRolePersistence.deleteRoleUsers(roleCodes);//删除角色关联的用户关系
        this.systemRolePersistence.deleteRolePermission(roleCodes);//删除角色关联的权限关系
        this.systemRolePersistence.deleteSystemRole(roleCodes);//删除角色
    }

    @Override
    public SystemRole getSystemRole(String roleCode) {
        return this.systemRolePersistence.getSystemRole(roleCode);
    }

    @Override
    public List<PermissionDefine> findRolePermissionDefine(String roleCode) {
        return this.systemRolePersistence.findRolePermissionDefine(roleCode);
    }

    @Override
    @Transactional(readOnly = false)
    public void reAssignPermission(String roleCode,String... permissionCodes) {
        this.systemRolePersistence.deleteRolePermission(roleCode);
        for (String permissionCode : permissionCodes) {
            Permission permission = new Permission();
            permission.setPermissionCode(permissionCode);
            permission.setRoleCode(roleCode);
            this.permissionPersistence.savePermission(permission);
        }
    }

    @Override
    public List<SystemRole> findAllSystemRole() {
        return this.systemRolePersistence.findAllSystemRole();
    }

    @Override
    public List<SystemRole> findSystemUserRole(String userName) {
        return this.systemRolePersistence.findSystemUserRole(userName);
    }

    @Override
    @Transactional(readOnly = false)
    public void reAssignSystemRole(String userName, String... roleCodes) {
        this.systemRolePersistence.deleteUserRole(userName);
        for (String roleCode:roleCodes){
            UserRole userRole = new UserRole();
            userRole.setUserName(userName);
            userRole.setRoleCode(roleCode);
            this.systemRolePersistence.saveUserRole(userRole);
        }
    }
}
