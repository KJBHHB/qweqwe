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
import system.persistence.IPermissionPersistence;
import system.service.IPermissionService;

import java.util.List;

@Service(IPermissionService.ID)
@Transactional(readOnly = true)
public class PermissionService implements IPermissionService {
    @Autowired
    private IPermissionPersistence permissionPersistence;
    @Override
    @Transactional(readOnly = false)
    public void assignPermission(String roleCode, String... permissionCodes) {
        for(String permissionCode : permissionCodes) {
            if (!this.permissionPersistence.isPermissionExist(roleCode,permissionCode)){
                Permission permission = new Permission();
                permission.setRoleCode(roleCode);
                permission.setPermissionCode(permissionCode);
                this.permissionPersistence.savePermission(permission);
            }
        }
    }

    @Override
    public boolean isPermissionCodeExist(String permissionCode) {
        return this.permissionPersistence.isPermissionCodeExist(permissionCode);
    }

    @Override
    @Transactional(readOnly = false)
    public void addOrUpdatePermissionDefine(PermissionDefine permissionDefine) {
        String permissionCode=permissionDefine.getPermissionCode();
        PermissionDefine dbDefine=this.permissionPersistence.getPermissionDefine(permissionCode);
        if(dbDefine==null) {
            dbDefine=permissionDefine;
        }else{
            String[] ignoreProperties= ArrayUtils.addAll(AuditEntity.PROPERTY_NAMES,"permissionDefineId");
            BeanUtils.copyProperties(permissionDefine,dbDefine,ignoreProperties);
        }
        this.permissionPersistence.savePermissionDefine(dbDefine);
    }

    @Override
    public List<String> findUserPermission(String username) {
        return this.permissionPersistence.findUserPermission(username);
    }

    @Override
    public DataPage<PermissionDefine> findPermissionDefine(int pageNumber, int pageSize) {
        return this.permissionPersistence.findPermissionDefine(pageNumber,pageSize);
    }

    @Override
    @Transactional(readOnly = false)
    public void deletePermissionDefine(String... permissionCodes) {
        this.permissionPersistence.deletePermission(permissionCodes);
        this.permissionPersistence.deletePermissionDefine(permissionCodes);
    }

    @Override
    public PermissionDefine getPermissionDefine(String permissionCode) {
        return this.permissionPersistence.getPermissionDefine(permissionCode);
    }

    @Override
    public List<PermissionDefine> findAllPermissionDefine() {
        return this.permissionPersistence.findAllPermissionDefine();
    }
}
