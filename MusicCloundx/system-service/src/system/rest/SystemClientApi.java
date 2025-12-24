package system.rest;

import commons.mvc.WebResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import system.api.ISystemClient;
import system.domain.SystemUser;
import system.service.IPermissionService;
import system.service.ISystemUserService;

import java.util.List;
@RestController
public class SystemClientApi implements ISystemClient {
    @Autowired
    private ISystemUserService systemUserService;
    @Autowired
    private IPermissionService permissionService;
    @Override
    public WebResult<SystemUser> getSystemUser(String username) {
        SystemUser systemUser=systemUserService.getSystemUser(username);
        return WebResult.createSuccessWebResult(systemUser);
    }

    @Override
    public WebResult<List<String>> findRoleNames(String username) {
        List<String> permissionCodes=this.permissionService.findUserPermission(username);
        return WebResult.createSuccessWebResult(permissionCodes);
    }
}
