package system.rest;

import commons.data.DataPage;
import commons.mvc.WebResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.*;
import system.domain.PermissionDefine;
import system.service.IPermissionService;

import java.util.List;

@RestController
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
@RequestMapping("/system")
public class PermissionDefineController {
    @Autowired
    private IPermissionService permissionService;
    @GetMapping("/findPermissionDefine")
    public WebResult<DataPage<PermissionDefine>> findPermissionDefine(
            @RequestParam(value = "pageNumber",defaultValue = "1") int pageNumber,
            @RequestParam(value = "pageSize",defaultValue = "10") int pageSize
    ){
        DataPage<PermissionDefine> dataPage=this.permissionService.findPermissionDefine(pageNumber,pageSize);
        return WebResult.createSuccessWebResult(dataPage);
    }
    @GetMapping("/findAllPermissionDefine")
    public WebResult<List<PermissionDefine>> findAllPermissionDefine(){
        List<PermissionDefine> permissionDefines=this.permissionService.findAllPermissionDefine();
        return WebResult.createSuccessWebResult(permissionDefines);
    }
    @GetMapping("/isPermissionCodeExist")
    public WebResult<Boolean> isPermissionCodeExist(@RequestParam(value = "permissionCode") String permissionCode){
        Boolean result=this.permissionService.isPermissionCodeExist(permissionCode);
        return WebResult.createSuccessWebResult(result);
    }

    @PostMapping("/addOrUpdatePermissionDefine")
    public WebResult<Void> addOrUpdatePermissionDefine(@RequestBody PermissionDefine permissionDefine){
        this.permissionService.addOrUpdatePermissionDefine(permissionDefine);
        return WebResult.createSuccessWebResult();
    }
    @DeleteMapping("/deletePermissionDefine")
    public WebResult<Void> deletePermissionDefine(@RequestParam(value = "permissionCodes") String[] permissionCodes){
        this.permissionService.deletePermissionDefine(permissionCodes);
        return WebResult.createSuccessWebResult();
    }
    @GetMapping("/getPermissionDefine")
    public WebResult<PermissionDefine> getPermissionDefine(@RequestParam(value = "permissionCode") String permissionCode){
        PermissionDefine result=this.permissionService.getPermissionDefine(permissionCode);
        return WebResult.createSuccessWebResult(result);
    }
}
