package system.rest;

import commons.data.DataPage;
import commons.mvc.WebResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.*;
import system.domain.Permission;
import system.domain.PermissionDefine;
import system.domain.SystemRole;
import system.service.ISystemRoleService;

import java.util.List;

@RestController
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
@RequestMapping("/system")
public class SystemRoleController {
    @Autowired
    private ISystemRoleService systemRoleService;
    @GetMapping("/findSystemRole")
    public WebResult<DataPage<SystemRole>> findSystemRole(
            @RequestParam(value = "pageNumber",defaultValue = "1") int pageNumber,
            @RequestParam(value = "pageSize",defaultValue = "10") int pageSize
    ){
        DataPage<SystemRole> page=this.systemRoleService.findSystemRole(pageNumber,pageSize);
        return WebResult.createSuccessWebResult(page);
    }
    @GetMapping("/findAllSystemRole")
    public WebResult<List<SystemRole>> findAllSystemRole(){
        List<SystemRole> page=this.systemRoleService.findAllSystemRole();
        return WebResult.createSuccessWebResult(page);
    }
    @GetMapping("/findSystemUserRole")
    public WebResult<List<SystemRole>> findSystemUserRole(@RequestParam(value = "userName") String userName){
        List<SystemRole> page=this.systemRoleService.findSystemUserRole(userName);
        return WebResult.createSuccessWebResult(page);
    }
    @DeleteMapping("/deleteSystemRole")
    public WebResult<Void> deleteSystemRole(@RequestParam(value = "roleCodes")String[] roleCodes){
        this.systemRoleService.deleteSystemRole(roleCodes);
        return WebResult.createSuccessWebResult();
    }
    @GetMapping("/isRoleCodeExist")
    public WebResult<Boolean> isRoleCodeExist(@RequestParam(value = "roleCode")String roleCode){
        Boolean isRoleCodeExist=this.systemRoleService.isRoleCodeExist(roleCode);
        return WebResult.createSuccessWebResult(isRoleCodeExist);
    }
    @PostMapping("/addOrUpdateSystemRole")
    public WebResult<Void> addOrUpdateSystemRole(@RequestBody SystemRole systemRole){
        this.systemRoleService.addOrUpdateSystemRole(systemRole);
        return WebResult.createSuccessWebResult();
    }
    @GetMapping("/getSystemRole")
    public WebResult<SystemRole> getSystemRole(@RequestParam(value = "roleCode")String roleCode){
        SystemRole systemRole=this.systemRoleService.getSystemRole(roleCode);
        return WebResult.createSuccessWebResult(systemRole);
    }
    @GetMapping("/findRolePermissionDefine")
    public WebResult<List<PermissionDefine>> findRolePermissionDefine(@RequestParam(value = "roleCode")String roleCode){
        List<PermissionDefine> permissionDefines=this.systemRoleService.findRolePermissionDefine(roleCode);
        return WebResult.createSuccessWebResult(permissionDefines);
    }
    @GetMapping("/reAssignPermission")
    public WebResult<Void> reAssignPermission(
            @RequestParam(value = "roleCode")String roleCode,
            @RequestParam(value = "permissionCodes")String[] permissionCodes){
        this.systemRoleService.reAssignPermission(roleCode,permissionCodes);
        return WebResult.createSuccessWebResult();
    }
    @GetMapping("/reAssignSystemRole")
    public WebResult<Void> reAssignSystemRole(
            @RequestParam(value = "userName")String userName,
            @RequestParam(value = "roleCodes")String[] roleCodes){
        this.systemRoleService.reAssignSystemRole(userName,roleCodes);
        return WebResult.createSuccessWebResult();
    }
}
