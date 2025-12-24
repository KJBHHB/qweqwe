package system.api;

import commons.mvc.WebResult;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import system.domain.SystemUser;

import java.util.List;

@HttpExchange("/system/api")
public interface ISystemClient {
    @GetExchange("/getSystemUser")
    public WebResult<SystemUser> getSystemUser(@RequestParam(value = "username")String username);
    @GetExchange("/findRoleNames")
    public WebResult<List<String>> findRoleNames(@RequestParam(value = "username")String username);
}
