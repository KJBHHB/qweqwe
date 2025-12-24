package gateway.security.rest;

import commons.mvc.WebResult;
import gateway.security.SecurityConfig;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    @PostMapping(SecurityConfig.LOGIN_SUCCESS)
    public WebResult<Authentication> loginSuccess(@RequestAttribute Authentication authentication) {
        return WebResult.createSuccessWebResult(authentication);
    }
    @PostMapping(SecurityConfig.LOGIN_FAILURE)
    public WebResult<String> loginFailure(@RequestAttribute String error) {
        return WebResult.createFailureWebResult(error);
    }
    @RequestMapping(value = SecurityConfig.REQUIRE_AUTHENTICATION)
    public WebResult<String> requireAuthentication(@RequestAttribute(required = false) String error) {
        return WebResult.createFailureWebResult(error);
    }
    @GetMapping(SecurityConfig.LOGOUT_SUCCESS)
    public WebResult<Authentication> logoutSuccess(@RequestAttribute(required = false) Authentication authentication) {
        return WebResult.createSuccessWebResult(authentication);
    }
}
