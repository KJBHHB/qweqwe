package system.runner;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import system.domain.PermissionDefine;
import system.domain.SystemRole;
import system.domain.SystemUser;
import system.service.IPermissionService;
import system.service.ISystemRoleService;
import system.service.ISystemUserService;

import java.io.InputStream;
import java.util.Iterator;

@Component
public class SystemRunner implements ApplicationRunner {
    @Value("${system.init-resource}")
    private Resource initResource;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private ISystemUserService systemUserService;
    @Autowired
    private ISystemRoleService systemRoleService;
    @Autowired
    private IPermissionService permissionService;
    @Override
    public void run(ApplicationArguments args) throws Exception {
        InputStream inputStream = initResource.getInputStream();
        JsonNode root=this.objectMapper.readTree(inputStream);
        SystemUser systemUser=this.objectMapper.readValue(root.toString(),SystemUser.class);
        String userName=systemUser.getUserName();
        if (!this.systemUserService.isUserNameExist(userName)) {
            this.systemUserService.addOrUpdateSystemUser(systemUser);
            JsonNode roleNode=root.get("systemRole");
            SystemRole systemRole=this.objectMapper.readValue(roleNode.toString(),SystemRole.class);
            String roleCode=systemRole.getRoleCode();
            if (!systemRoleService.isRoleCodeExist(roleCode)){//判断角色不存在
                this.systemRoleService.addOrUpdateSystemRole(systemRole);
                this.systemRoleService.assignSystemRole(userName,roleCode);//给用户分配一个或多个角色
            }
            //处理权限
            ArrayNode permissionDefineNode= (ArrayNode) roleNode.get("permissionDefine");
            Iterator<JsonNode> iterator= permissionDefineNode.elements();
            while (iterator.hasNext()) {
                JsonNode node=iterator.next();
                PermissionDefine permissionDefine=this.objectMapper.readValue(node.toString(),PermissionDefine.class);
                String permissionCode=permissionDefine.getPermissionCode();
                if (!this.permissionService.isPermissionCodeExist(permissionCode)){
                    this.permissionService.addOrUpdatePermissionDefine(permissionDefine);
                    this.permissionService.assignPermission(roleCode,permissionCode);
                }
            }
        }
        inputStream.close();
    }
}
