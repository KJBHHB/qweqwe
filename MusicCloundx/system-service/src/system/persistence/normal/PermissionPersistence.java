package system.persistence.normal;

import commons.audit.AuditEntity;
import commons.data.DataPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Repository;
import system.domain.Permission;
import system.domain.PermissionDefine;
import system.domain.SystemUser;
import system.persistence.IPermissionPersistence;
import system.persistence.normal.repository.IPermissionDefineRepository;
import system.persistence.normal.repository.IPermissionRepository;

import java.util.List;

@Repository
public class PermissionPersistence implements IPermissionPersistence {
    @Autowired
    private IPermissionRepository permissionRepository;
    @Autowired
    private IPermissionDefineRepository permissionDefineRepository;
    @Override
    public void savePermission(Permission permission) {
        this.permissionRepository.save(permission);
    }

    @Override
    public boolean isPermissionCodeExist(String permissionCode) {
        return this.permissionDefineRepository.existsByPermissionCode(permissionCode);
    }

    @Override
    public PermissionDefine getPermissionDefine(String permissionCode) {
        return this.permissionDefineRepository.getByPermissionCode(permissionCode);
    }

    @Override
    public void savePermissionDefine(PermissionDefine permissionDefine) {
        this.permissionDefineRepository.save(permissionDefine);
    }

    @Override
    public List<String> findUserPermission(String username) {
        return this.permissionRepository.findUserPermission(username);
    }

    @Override
    public boolean isPermissionExist(String roleCode, String permissionCode) {
        return this.permissionRepository.existsByRoleCodeAndPermissionCode(roleCode,permissionCode);
    }

    @Override
    public DataPage<PermissionDefine> findPermissionDefine(int pageNumber, int pageSize) {
        Sort sort=Sort.by(Sort.Direction.DESC, AuditEntity.CREATED_DATE);//排序
        Pageable pageable = PageRequest.of(pageNumber-1, pageSize,sort);//分页
        Page<PermissionDefine> data= this.permissionDefineRepository.findAll(pageable);
        List<PermissionDefine> content=data.getContent();//查询结果
        long totalCount=data.getTotalElements();//总条数
        return DataPage.createDataPage(content,pageNumber,pageSize,totalCount);
    }

    @Override
    public void deletePermission(String... permissionCodes) {
        this.permissionRepository.deleteByPermissionCodeIn(permissionCodes);
    }

    @Override
    public void deletePermissionDefine(String... permissionCodes) {
        this.permissionDefineRepository.deleteByPermissionCodeIn(permissionCodes);
    }

    @Override
    public List<PermissionDefine> findAllPermissionDefine() {
        Sort sort=Sort.by(Sort.Direction.DESC, AuditEntity.CREATED_DATE);
        return this.permissionDefineRepository.findAll(sort);
    }
}
