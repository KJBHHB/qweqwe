package system.rest;

import commons.data.DataPage;
import commons.mvc.WebResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.*;
import system.domain.AuthLog;
import system.service.IAuthLogService;

@RestController
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
@RequestMapping("/system")
public class AuthLogController {
    @Autowired
    private IAuthLogService authLogService;
    @PostMapping("/findAuthLog")
    public WebResult<DataPage<AuthLog>> findAuthLog(
            @RequestBody AuthLog authLog,
            @RequestParam(value = "pageNumber",defaultValue = "1") int pageNumber,
            @RequestParam(value = "pageSize",defaultValue = "10") int pageSize) {
        DataPage<AuthLog> authLogPage=this.authLogService.findAuthLog(authLog,pageNumber,pageSize);
        return WebResult.createSuccessWebResult(authLogPage);
    }
}
