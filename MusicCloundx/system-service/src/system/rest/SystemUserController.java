package system.rest;

import commons.data.DataPage;
import commons.mvc.WebResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.*;
import system.domain.SystemUser;
import system.dto.UserPassword;
import system.service.ISystemUserService;

@RestController
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
@RequestMapping("/system")
public class SystemUserController {
    @Autowired
    private ISystemUserService systemUserService;
    @PostMapping("/addOrUpdateSystemUser")
    public WebResult<Void> addOrUpdateSystemUser(@RequestBody SystemUser systemUser) {
        this.systemUserService.addOrUpdateSystemUser(systemUser);
        return WebResult.createSuccessWebResult();
    }
    @GetMapping("/getSystemUser")
    @Operation(summary = "获取用户",description = "按用户名获取用户",parameters = {
            @Parameter(name = "username",description = "用户名")
    })
    public WebResult<SystemUser> getSystemUser(@RequestParam(value = "userName") String userName) {
        SystemUser systemUser=this.systemUserService.getSystemUser(userName);
        return WebResult.createSuccessWebResult(systemUser);
    }
    @PostMapping("/findSystemUser")
    public WebResult<DataPage<SystemUser>> findSystemUser(
            @RequestBody SystemUser systemUser,
            @RequestParam(value = "pageNumber",defaultValue = "1") int pageNumber,
            @RequestParam(value = "pageSize",defaultValue = "10") int pageSize) {
        DataPage<SystemUser> userDataPage=this.systemUserService.findSystemUser(systemUser,pageNumber,pageSize);
        return WebResult.createSuccessWebResult(userDataPage);
    }
    @GetMapping("/isUserNameExist")
    public WebResult<Boolean> isUserNameExist(@RequestParam(value = "userName") String userName) {
        Boolean isUserNameExist=this.systemUserService.isUserNameExist(userName);
        return WebResult.createSuccessWebResult(isUserNameExist);
    }
    @DeleteMapping("/deleteSystemUser")
    public WebResult<Void> deleteSystemUser(@RequestParam(value = "userNames") String[] userNames) {
        this.systemUserService.deleteSystemUser(userNames);
        return WebResult.createSuccessWebResult();
    }
    @PostMapping("/updatePassword")
    public WebResult<Void> updatePassword(@RequestParam(value = "userName") String userName,
             @RequestParam(value = "sourcePassword") String sourcePassword,
             @RequestParam(value = "newPassword") String newPassword) {
        this.systemUserService.updatePassword(userName,sourcePassword,newPassword);
        return WebResult.createSuccessWebResult();
    }
    @GetMapping("/activatedSystemUser")
    public WebResult<SystemUser> activatedSystemUser(
            @RequestParam(value = "userName") String userName,
            @RequestParam(value = "activated") boolean activated) {
        this.systemUserService.activatedSystemUser(userName,activated);
        return WebResult.createSuccessWebResult();
    }
    @PostMapping("/updateSystemUserPassword")
    public WebResult<Void> updateSystemUserPassword(@RequestBody UserPassword userPassword) {
        this.systemUserService.resetPassword(userPassword.getUserName(),userPassword.getPassword());
        return WebResult.createSuccessWebResult();
    }
}
