package system.service.normal;

import commons.audit.AuditEntity;
import commons.data.DataPage;
import lombok.extern.apachecommons.CommonsLog;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import system.domain.SystemUser;
import system.persistence.ISystemRolePersistence;
import system.persistence.ISystemUserPersistence;
import system.service.ISystemUserService;

@Service(ISystemUserService.ID)
@Transactional(readOnly = true)
@CacheConfig(cacheNames = {
     ISystemUserService.ID
})
@CommonsLog
public class SystemUserService implements ISystemUserService {
    @Autowired
    private ISystemUserPersistence systemUserPersistence;
    @Autowired
    private ISystemRolePersistence systemRolePersistence;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    @Transactional(readOnly = false)
    public void addOrUpdateSystemUser(SystemUser systemUser) {
        String userName=systemUser.getUserName();
        SystemUser dbUser=this.systemUserPersistence.getSystemUserByUserName(userName);
        if (dbUser!=null){
            String[] ignoreProperties= ArrayUtils.addAll(AuditEntity.PROPERTY_NAMES,
                    "userId","userName","activated","password");
            BeanUtils.copyProperties(systemUser,dbUser,ignoreProperties);
        }else{
            String password=systemUser.getPassword();
            systemUser.setActivated(true);
            if (StringUtils.isNotBlank(password)){
                String encodedPassword=passwordEncoder.encode(password);
                systemUser.setPassword(encodedPassword);
            }
            dbUser=systemUser;
        }
        this.systemUserPersistence.saveSystemUser(dbUser);
    }

    @Override
    public SystemUser getSystemUser(String username) {
        return this.systemUserPersistence.getSystemUserByUserName(username);
    }

    @Override
    public DataPage<SystemUser> findSystemUser(SystemUser example,int pageNumber, int pageSize) {
        return this.systemUserPersistence.findSystemUser(example,pageNumber-1,pageSize);
    }

    @Override
    public Boolean isUserNameExist(String username) {
        return this.systemUserPersistence.isUserNameExist(username);
    }

    @Override
    @Transactional(readOnly = false)
    public void deleteSystemUser(String... usernames) {
        this.systemUserPersistence.deleteSystemUser(usernames);
        this.systemRolePersistence.deleteUserRole(usernames);
    }

    @Override
    @Transactional(readOnly = false)
    public void updatePassword(String username, String sourcePassword, String newPassword) {
        SystemUser systemUser=this.systemUserPersistence.getSystemUserByUserName(username);
        Assert.notNull(systemUser,"user not found");
        String dbPassword=systemUser.getPassword();
        boolean isMatch=this.passwordEncoder.matches(sourcePassword,dbPassword);
        Assert.isTrue(isMatch,"password incorrect");
        String encPassword=this.passwordEncoder.encode(newPassword);
        this.systemUserPersistence.updatePassword(username,encPassword);
    }

    @Override
    @Transactional(readOnly = false)
    public void activatedSystemUser(String userName, boolean activated) {
        SystemUser systemUser=this.systemUserPersistence.getSystemUserByUserName(userName);
        systemUser.setActivated(activated);
        this.systemUserPersistence.saveSystemUser(systemUser);
    }

    @Override
    @Transactional(readOnly = false)
    public void resetPassword(String userName, String password) {
        SystemUser systemUser=this.systemUserPersistence.getSystemUserByUserName(userName);
        String encPassword=this.passwordEncoder.encode(password);
        systemUser.setPassword(encPassword);
        this.systemUserPersistence.saveSystemUser(systemUser);
    }
}
