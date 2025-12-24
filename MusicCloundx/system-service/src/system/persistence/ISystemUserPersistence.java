package system.persistence;

import commons.data.DataPage;
import system.domain.SystemUser;

public interface ISystemUserPersistence {
    void saveSystemUser(SystemUser systemUser);

    SystemUser getSystemUserByUserName(String userName);

    DataPage<SystemUser> findSystemUser(SystemUser example,int pageNumber, int pageSize);

    Boolean isUserNameExist(String username);

    void deleteSystemUser(String... usernames);

    void updatePassword(String username, String encPassword);
}
