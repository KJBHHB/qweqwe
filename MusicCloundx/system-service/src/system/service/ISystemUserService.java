package system.service;

import commons.data.DataPage;
import system.domain.SystemUser;

public interface ISystemUserService {
    public static final String ID = "systemUserService";

    void addOrUpdateSystemUser(SystemUser systemUser);

    SystemUser getSystemUser(String username);

    DataPage<SystemUser> findSystemUser(SystemUser example,int pageNumber, int pageSize);

    Boolean isUserNameExist(String username);

    void deleteSystemUser(String... usernames);

    void updatePassword(String username, String sourcePassword, String newPassword);

    void activatedSystemUser(String userName, boolean activated);

    void resetPassword(String userName, String password);
}
