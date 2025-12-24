package gateway.security.authentication;

import commons.mvc.WebResult;
import gateway.security.util.JwtUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.MessageSourceAware;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import system.api.ISystemClient;
import system.domain.SystemUser;

import java.util.List;
import java.util.Locale;

@Component
public class UserNamePasswordAuthenticationProvider implements AuthenticationProvider, MessageSourceAware {
    private MessageSource messageSource;
    @Autowired
    private ISystemClient systemClient;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Value("${spring.application.name}")
    private String applicationName;
    @Value("${framework.security.expires-second}")
    private int expiresSecond;
    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        UsernamePasswordAuthenticationToken token = (UsernamePasswordAuthenticationToken) authentication;
        UserTokenDetail detail= (UserTokenDetail) token.getDetails();
        Locale locale=detail.getLocale();
        String username=token.getPrincipal().toString();
        String credentials=token.getCredentials().toString();
        if (StringUtils.isBlank(username)) {
            String message=this.messageSource.getMessage("security.login.username.empty",null,locale);
            BadCredentialsException exception=new BadCredentialsException(message);
            throw exception;
        }
        if (StringUtils.isBlank(credentials)) {
            String message=this.messageSource.getMessage("security.login.password.empty",null,locale);
            BadCredentialsException exception=new BadCredentialsException(message);
            throw exception;
        }
        WebResult<SystemUser> userWebResult=this.systemClient.getSystemUser(username);
        if (!userWebResult.isSuccess()){
            AuthenticationServiceException exception=new AuthenticationServiceException(userWebResult.getError());
            throw exception;
        }
        SystemUser systemUser=userWebResult.getData();
        if (systemUser==null) {
            String message=this.messageSource.getMessage("security.login.user.not-found",new String[]{username},locale);
            AuthenticationServiceException exception=new AuthenticationServiceException(message);
            throw exception;
        }
        if (!systemUser.getActivated()) {
            String message=this.messageSource.getMessage("security.login.user.not-activated",new String[]{username},locale);
            AuthenticationServiceException exception=new AuthenticationServiceException(message);
            throw exception;
        }
        String password=systemUser.getPassword();
        if (!this.passwordEncoder.matches(credentials,password)){
            String message=this.messageSource.getMessage("security.login.user.password.wrong",null,locale);
            BadCredentialsException exception=new BadCredentialsException(message);
            throw exception;
        }
        WebResult<List<String>> roleNamesResult=this.systemClient.findRoleNames(username);
        if (!roleNamesResult.isSuccess()){
            AuthenticationServiceException exception=new AuthenticationServiceException(roleNamesResult.getError());
            throw exception;
        }
        List<String> roleNames=roleNamesResult.getData();
        if (roleNames.isEmpty()) {
            String message=this.messageSource.getMessage("security.login.user.no-authority",new String[]{username},locale);
            BadCredentialsException exception = new BadCredentialsException(message);
            throw exception;
        }
        List<GrantedAuthority> authorities=AuthorityUtils.createAuthorityList(roleNames);
        UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(username,password,authorities);
        String accessToken= JwtUtil.encodeJwt(applicationName,username,password,expiresSecond);
        detail.setAccessToken(accessToken);
        detail.setUser(systemUser);
        authToken.setDetails(detail);
        return authToken;
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }

    @Override
    public void setMessageSource(MessageSource messageSource) {
        this.messageSource = messageSource;
    }
}
