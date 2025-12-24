package system.persistence.normal;

import commons.audit.AuditEntity;
import commons.data.DataPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import system.domain.PermissionDefine;
import system.domain.SystemRole;
import system.domain.UserRole;
import system.persistence.ISystemRolePersistence;
import system.persistence.normal.repository.IPermissionDefineRepository;
import system.persistence.normal.repository.IPermissionRepository;
import system.persistence.normal.repository.ISystemRoleRepository;
import system.persistence.normal.repository.IUserRoleRepository;

import java.util.List;

@Repository
public class SystemRolePersistence implements ISystemRolePersistence {
    @Autowired
    private IUserRoleRepository userRoleRepository;
    @Autowired
    private IPermissionDefineRepository permissionDefineRepository;
    @Autowired
    private ISystemRoleRepository systemRoleRepository;
    @Autowired
    private IPermissionRepository permissionRepository;
    @Override
    public void saveUserRole(UserRole userRole) {
        this.userRoleRepository.save(userRole);
    }

    @Override
    public boolean isRoleCodeExist(String roleCode) {
        return this.systemRoleRepository.existsByRoleCode(roleCode);
    }

    @Override
    public SystemRole getSystemRole(String roleCode) {
        return this.systemRoleRepository.getSystemRoleByRoleCode(roleCode);
    }

    @Override
    public void saveSystemRole(SystemRole systemRole) {
        this.systemRoleRepository.save(systemRole);
    }

    @Override
    public void deleteUserRole(String... usernames) {
        this.userRoleRepository.deleteByUserNameIn(usernames);
    }

    @Override
    public boolean isUserRoleExist(String userName, String roleCode) {
        return this.userRoleRepository.existsByUserNameAndRoleCode(userName,roleCode);
    }

    @Override
    public DataPage<SystemRole> findSystemRole(int pageNumber, int pageSize) {
        Sort sort=Sort.by(Sort.Direction.DESC, AuditEntity.CREATED_DATE);//排序
        Pageable pageable = PageRequest.of(pageNumber-1, pageSize,sort);//分页
        Page<SystemRole> data= this.systemRoleRepository.findAll(pageable);
        List<SystemRole> content=data.getContent();//查询结果
        long totalCount=data.getTotalElements();//总条数
        return DataPage.createDataPage(content,pageNumber,pageSize,totalCount);
    }

    @Override
    public void deleteRoleUsers(String... roleCodes) {
        this.userRoleRepository.deleteByRoleCodeIn(roleCodes);
    }

    @Override
    public void deleteRolePermission(String... roleCodes) {
        this.permissionRepository.deleteByRoleCodeIn(roleCodes);
    }

    @Override
    public void deleteSystemRole(String... roleCodes) {
        this.systemRoleRepository.deleteByRoleCodeIn(roleCodes);
    }

    @Override
    public List<PermissionDefine> findRolePermissionDefine(String roleCode) {
        return this.permissionDefineRepository.findRolePermissionDefine(roleCode);
    }

    @Override
    public List<SystemRole> findAllSystemRole() {
        Sort sort=Sort.by(Sort.Direction.DESC, AuditEntity.CREATED_DATE);//排序
        return this.systemRoleRepository.findAll(sort);
    }

    @Override
    public List<SystemRole> findSystemUserRole(String userName) {
        return this.systemRoleRepository.findSystemUserRole(userName);
    }
}
