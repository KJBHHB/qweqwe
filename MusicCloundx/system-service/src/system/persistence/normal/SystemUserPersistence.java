package system.persistence.normal;

import commons.audit.AuditEntity;
import commons.data.DataPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Repository;
import system.domain.SystemUser;
import system.persistence.ISystemUserPersistence;
import system.persistence.normal.mapper.ISystemUserMapper;
import system.persistence.normal.repository.ISystemUserRepository;

import java.util.List;

@Repository
public class SystemUserPersistence implements ISystemUserPersistence {
    @Autowired
    private ISystemUserMapper systemUserMapper;
    @Autowired
    private ISystemUserRepository systemUserRepository;
    @Override
    public void saveSystemUser(SystemUser systemUser) {
        this.systemUserRepository.save(systemUser);
    }

    @Override
    public SystemUser getSystemUserByUserName(String userName) {
        return this.systemUserRepository.getByUserName(userName);
    }

    @Override
    public DataPage<SystemUser> findSystemUser(SystemUser example,int pageNumber, int pageSize) {
        Sort sort=Sort.by(Sort.Direction.DESC, AuditEntity.CREATED_DATE);//排序
        Pageable pageable = PageRequest.of(pageNumber, pageSize,sort);//分页
        Example ex= Example.of(example,ExampleMatcher.matchingAll().withIgnoreNullValues().withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING));
        Page<SystemUser> data= this.systemUserRepository.findAll(ex,pageable);
        List<SystemUser> content=data.getContent();//查询结果
        long totalCount=data.getTotalElements();//总条数
        return DataPage.createDataPage(content,pageNumber+1,pageSize,totalCount);
    }

    @Override
    public Boolean isUserNameExist(String username) {
        return this.systemUserRepository.existsByUserName(username);
    }

    @Override
    public void deleteSystemUser(String... usernames) {
        this.systemUserRepository.deleteByUserNameIn(usernames);
    }

    @Override
    public void updatePassword(String username, String encPassword) {
        this.systemUserRepository.updatePassword(username,encPassword);
    }
}
